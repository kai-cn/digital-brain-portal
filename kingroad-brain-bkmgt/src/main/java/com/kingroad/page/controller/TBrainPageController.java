package com.kingroad.page.controller;


import com.kingroad.board.domain.TBrainBoard;
import com.kingroad.board.domain.TBrainBoardSetting;
import com.kingroad.util.SnowFlakeConfig;
import com.kingroad.util.StringUtils;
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
import java.util.*;

@Controller("tBrainPageController")
@RequestMapping({"/page/tBrain"})
@Slf4j
public class TBrainPageController {
    @Autowired
    protected TBrainPageService tBrainPageService;

    @Autowired
    protected SnowFlakeConfig snowFlakeConfig;

    private static HashSet<Integer> hashSet = new HashSet<>();

    static {
        hashSet.add(1);
        hashSet.add(2);
        hashSet.add(3);
    }

    @ApiOperation(value = "根据类型id及pageSize和pageNum进行分页查询 ")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "pageSize", value = "分页大小", defaultValue = "10", paramType = "query", dataType = "int", required = false),
            @ApiImplicitParam(name = "pageNumber", value = "页数", defaultValue = "1", paramType = "query", dataType = "int", required = false),
            @ApiImplicitParam(name = "name", value = "名称", defaultValue = "", paramType = "query", dataType = "string", required = false),
    })
    @RequestMapping(method = {RequestMethod.GET}, value = "pageDataList")
    @ResponseBody
    public EuiPage<TBrainPage> pageDataList(Integer pageSize, Integer pageNumber, TBrainPage tBrainPage) {
        EuiPage<TBrainPage> up = new EuiPage<>();
        try {
            if (!hashSet.contains(tBrainPage.getPageType())) {
                return up;
            }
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
        if (StringUtils.isNull(tBrainPage)) {
            return RetData.error(500, "没有对象");
        }
        return RetData.succuess(tBrainPage);
    }


    @ApiOperation(value = "增加或修改对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "/saveOrUpdateTBrain")
    @ResponseBody
    public RetData saveOrUpdateTBrain(@RequestBody TBrainPage tBrainPage) {
        JsonRequestContext.setJsonCreator(new JsonCreator());
        try {
            //参数对象为空则执行新增
            if (StringUtil.isNullOrEmpty(tBrainPage.getId())) {
                tBrainPage.setId(snowFlakeConfig.snowFlakeId());
                System.out.println(tBrainPage.getCreateUser());
                tBrainPage.setCreateTime(new Date());
                tBrainPage.setCreateUser(Objects.requireNonNull(AuthContext.getCurrentUser()).getUserName());
                tBrainPageService.save(tBrainPage);
                return RetData.succuess(tBrainPage, "新增成功");
            } else {
                //参数对象不为空则执行修改，先用参数的boardId查询出原先的page对象
                TBrainPage tBrainPageOld = tBrainPageService.findById(TBrainPage.Fields.tableName, tBrainPage.getId());
                //如果新旧page对象的boardId不一样则需要把board表的默认页面清空，不一样直接修改
                if (!tBrainPageOld.getBoardId().equals(tBrainPage.getBoardId())) {
                    String boarIdOld = tBrainPageOld.getBoardId();
                    TBrainBoard tBrainBoard = tBrainPageService.findBoardById(boarIdOld);
                    if (StringUtils.isNotNull(tBrainBoard) && tBrainPage.getId().equals(tBrainBoard.getBoardDefaultPageId())) {
                        tBrainPageService.deleteDefaultPage(TBrainBoard.Fields.tableName, tBrainPage.getId());
                    }
                }
                tBrainPageService.update(tBrainPage);
                return RetData.succuess(tBrainPage, "更新成功");
            }
        } catch (Exception e) {
            return RetData.error(500, "未知错误");
        }
    }

    @ApiOperation(value = "根据id删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainById")
    @ResponseBody
    public RetData delTBrainById(@RequestBody String pageId) {
        try {
            List<TBrainBoardSetting> setting = tBrainPageService.findTBrainBoardSettingById(TBrainBoardSetting.Fields.tableName, pageId);
            if (setting.size() == 0) {
                //删除页面表中页面对象和配置（setting）中的关联对象
                tBrainPageService.deleteByProp(TBrainPage.Fields.idName, pageId);
                tBrainPageService.deleteDefaultPage(TBrainBoard.Fields.tableName, pageId);
                return RetData.succuess("删除成功");
            } else {
                return RetData.error("已被群组使用，无法删除");
            }
        } catch (Exception e) {
            return RetData.error(500, "未知错误");
        }
    }

    @ApiOperation(value = "根据id批量删除对象")
    @RequestMapping(method = {RequestMethod.POST}, value = "delTBrainsById")
    @ResponseBody
    public RetData delTBrainsById(@RequestBody String str) {
        try {
            int index = 0;
            //前端传过来的id参数用逗号拼接成了一个字符串，所以需要分解拿到所有被删除的id
            String[] arr = str.split(",");
            List<String> ids = new ArrayList<>(Arrays.asList(arr));
            for (String pageId : ids) {
                List<TBrainBoardSetting> setting = tBrainPageService.findTBrainBoardSettingById(TBrainBoardSetting.Fields.tableName, pageId);
                if (setting.size() != 0) {
                    //setting.size() != 0表示配置表中页面被群组使用不能被删除
                    index++;
                } else {
                    tBrainPageService.deleteDefaultPage(TBrainBoard.Fields.tableName, pageId);
                    tBrainPageService.deletePage(TBrainPage.Fields.tableName, pageId);
                }
            }

            if (index > 0) {
                return RetData.error(500, "某些页面被群组使用，无法删除");
            } else {
                return RetData.succuess("删除成功");
            }

        } catch (Exception e) {
            log.error(e.getMessage());
            return RetData.error(500, "未知错误");
        }
    }


    //E:/filesave
    @Value("${kingroad.resource.path}")
    private String resourcePath;

    //http://172.30.1.62:8022
    @Value("${kingroad.resource.host}")
    private String resourceHost;

    @Value("${kingroad.resource.img.size}")
    private long imgMaxSiz;

    @Value("${kingroad.resource.img.type}")
    private String imgType;

    @ApiOperation(value = "上传图片")
    @RequestMapping(method = {RequestMethod.POST}, value = "filesave")
    @ResponseBody
    public RetData uploadImage(@RequestBody MultipartFile multipartFile) {
        try {
            long size = multipartFile.getSize();
            if (size > imgMaxSiz * 1024 * 1024) {
                return RetData.error(500, "图片大小限制20MB以下");
            }
            //  确定扩展名
            String original = multipartFile.getOriginalFilename();
            String ext = original.substring(original.lastIndexOf("."));
            if (!imgType.contains(ext.replace(".", ""))) {
                return RetData.error(500, "图片格式限制：jpg,jpeg,gif,png,bmp");
            }
            //  确定要上传的路径
            File folder = new File(resourcePath);
            //  创建路径以确保路径存在
            folder.mkdirs();
            //  创建随机的文件名
            String name = UUID.randomUUID().toString();

            String fullName = name + ext;
            log.debug("即将上传的文件名为:{}", fullName);
            //  创建上传文件路径的File对象
            File file = new File(folder, fullName);
            //  执行保存文件到服务器硬盘
            log.debug("{}", file.getAbsolutePath());
            multipartFile.transferTo(file);
            //  拼接一个可以访问静态资源的url
            //  http://172.30.1.62:8022/H:/filesave/xxxx.xxx
            String url = "/" + fullName;
            //  返回上传信息
            return RetData.succuess(url);
        } catch (Exception e) {
            return RetData.error(500, "未知错误");
        }
    }

}

