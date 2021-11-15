package com.kingroad.page.controller;

import com.github.pagehelper.PageInfo;
import com.kingroad.util.SnowFlakeConfig;
import com.kuiren.auth.AuthContext;
import com.kuiren.common.easyui.EuiPage;
import com.kuiren.common.easyui.JsonRequestContext;
import com.kuiren.common.easyui.RetData;
import com.kuiren.common.json.JsonCreator;
import com.kuiren.common.page.Page;
import com.kuiren.common.util.JdbcUtil;
import com.kuiren.common.util.StringUtil;
import com.kingroad.page.domain.TBrainPage;
import com.kingroad.page.service.TBrainPageService;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.*;

@Controller("tBrainPageController")
@RequestMapping({"/page/tBrain"})
@Slf4j
public class TBrainPageController {
    @Autowired
    protected TBrainPageService tBrainPageService;

    @Autowired
    protected SnowFlakeConfig snowFlakeConfig;

    @Value("${kingroad.resource.path}")
    private File resourcePath;

    @Value("${kingroad.resource.host}")
    private String resourceHost;

    @ApiOperation(value = "根据类型id及pageSize和pageNum进行分页查询 ")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageSize", value = "分页大小", defaultValue = "10", paramType = "query", dataType = "int", required = false),
            @ApiImplicitParam(name = "pageNumber", value = "页数", defaultValue = "1", paramType = "query", dataType = "int", required = false),
            @ApiImplicitParam(name = "name", value = "名称", defaultValue = "", paramType = "query", dataType = "string", required = false),
    })

    @RequestMapping(method = {RequestMethod.GET}, value = "pageAllList")
    @ResponseBody
    public RetData pageList(Integer pageSize, Integer pageNumber) {
        if (pageNumber == null) {
            pageNumber = 1;
        }
        List<Map<String, String>> allPage = tBrainPageService.findAllPage(TBrainPage.Fields.tableName, pageSize, pageNumber);
        System.out.println(allPage.toString());
        return RetData.succuess(allPage);
    }

    @RequestMapping(method = {RequestMethod.POST}, value = "pageDataList")
    @ResponseBody
    public EuiPage<TBrainPage> pageDataList(Integer pageSize, Integer pageNumber, TBrainPage tBrainPage) {
        EuiPage<TBrainPage> up = new EuiPage<>();
        try {
            Page<TBrainPage> page = new Page<>(pageSize);
            page.setPageNo(pageNumber);
            page.setMeta(JdbcUtil.distill(tBrainPage));
            page = tBrainPageService.findPageByPage(page);
            up.setTotal(page.getTotalCount());
            up.setRows(page.getResult());
        } catch (Exception e) {
            log.error("tBrain 中的 pageDataList ERROR", e);
        }
        JsonCreator jc = new JsonCreator().setDateFormat("yyyy-MM-dd hh:mm:ss");
        JsonRequestContext.setJsonCreator(jc);
        return up;
    }

    @ApiOperation(value = "根据id获取对象")
    @RequestMapping(method = {RequestMethod.GET}, value = "getTBrainById")
    @ResponseBody
    public RetData getTBrainById(String id) {
        TBrainPage tBrainPage = tBrainPageService.findById(id);
        return RetData.succuess(tBrainPage);
    }

    @ApiOperation(value = "图片保存")
    @RequestMapping(method = {RequestMethod.POST}, value = "uploadImage")
    @ResponseBody
    public String uploadImage(MultipartFile multipartFile) throws IOException {
        //  确定要上传的路径
        File folder = new File(String.valueOf(resourcePath));
        //  创建路径以确保路径存在
        folder.mkdirs();
        //  创建随机的文件名
        String name = UUID.randomUUID().toString();
        //  确定扩展名
        String original = multipartFile.getOriginalFilename();
        String ext = original.substring(
                original.lastIndexOf("."));
        String fullName = name + ext;
        log.debug("即将上传的文件名为:{}", fullName);
        //  创建上传文件路径的File对象
        File file = new File(folder, fullName);
        //  执行保存文件到服务器硬盘
        log.debug("{}", file.getAbsolutePath());
        multipartFile.transferTo(file);
        //  拼接一个可以访问静态资源的url
        //  http://localhost:8030/xxxx.jpg
        //  返回上传信息
        return resourceHost + "/" + fullName;
    }


    @ApiOperation(value = "增加或修改对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrain")
    @ResponseBody
    public RetData saveOrUpdateTBrain(@RequestBody TBrainPage tBrainPage) {
        JsonRequestContext.setJsonCreator(new JsonCreator());
        try {
            if (StringUtil.isNullOrEmpty(tBrainPage.getId())) {
                tBrainPage.setId(snowFlakeConfig.snowFlakeId());
                tBrainPage.setCreateTime(new Date());
                tBrainPage.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
                tBrainPageService.save(tBrainPage);
                return RetData.succuess(tBrainPage, "新增成功");
            } else {
                tBrainPageService.update(tBrainPage);
                return RetData.succuess(tBrainPage, "更新成功");
            }
        } catch (Exception e) {
            return RetData.error(402, "未知错误");
        }
    }

    @ApiOperation(value = "根据id删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainById")
    @ResponseBody
    public RetData delTBrainById(String id) {

        try {
            TBrainPage tBrainPage = tBrainPageService.findById(id);
            if (tBrainPage.getBoardId() == null) {
                tBrainPageService.deleteByProp(TBrainPage.Fields.idName, id);
                return RetData.succuess("删除成功");
            } else {
                return RetData.error("已被群组使用，无法删除");
            }
        } catch (Exception e) {
            return RetData.error("未处理错误：" + e.getMessage());
        }
    }

    @ApiOperation(value = "根据id批量删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainsById")
    @ResponseBody
    public RetData delTBrainsById(String str) {
        try {
            String[] arr = str.split(",");
            List<String> ids = new ArrayList<>(Arrays.asList(arr));
            for (String id : ids) {
                tBrainPageService.deleteByProp(TBrainPage.Fields.idName, id);
            }
            return RetData.succuess("删除成功");
        } catch (Exception e) {
            return RetData.error("未处理错误：" + e.getMessage());
        }
    }

    @ApiOperation(value = "根据名称或者版块获取对象")
    @RequestMapping(method = {RequestMethod.GET}, value = "selTBrains")
    @ResponseBody
    public RetData selTBrainsByPageName(String pageName, String boardId) {
        if (pageName == null || pageName.equals("")) {
            List<TBrainPage> list = tBrainPageService.findPagesByBoardId(TBrainPage.Fields.tableName, boardId);
            List<Map<String, String>> pages = new ArrayList<>();
            for (TBrainPage t : list) {
                Map<String, String> map = new HashMap<>();
                map.put("name", t.getPageName());
                map.put("parent", t.getBoardId());
                map.put("type", t.getPageType().toString());
                map.put("action", t.getPageAction());
                map.put("imgPath", t.getPageImage());
                map.put("content", t.getPageDesc());
                pages.add(map);
            }
            return RetData.succuess(pages);
        } else if (boardId == null || "".equals(boardId)) {
            List<TBrainPage> list = tBrainPageService.findByPageName(TBrainPage.Fields.tableName, pageName);
            if (list == null) {
                return RetData.error("无法找到该页面");
            } else {
                List<Map<String, String>> pages = new ArrayList<>();
                for (TBrainPage t : list) {
                    Map<String, String> map = new HashMap<>();
                    map.put("name", t.getPageName());
                    map.put("parent", t.getBoardId());
                    map.put("type", t.getPageType().toString());
                    map.put("action", t.getPageAction());
                    map.put("imgPath", t.getPageImage());
                    map.put("content", t.getPageDesc());
                    pages.add(map);
                }
                return RetData.succuess(pages);
            }
        } else {
            TBrainPage tBrainPage = tBrainPageService.findByPageNameAndBoardId(TBrainPage.Fields.tableName, pageName, boardId);
            return RetData.succuess(tBrainPage);
        }
    }
}

