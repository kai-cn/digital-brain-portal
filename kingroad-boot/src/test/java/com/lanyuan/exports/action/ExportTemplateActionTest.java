/**
 * Copyright 2016-2030 this code originate from mgicode framework, using it under the below License
 * <p>
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 * <p>
 * http://www.apache.org/licenses/LICENSE-2.0
 * <p>
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.lanyuan.exports.action;

import com.kuiren.common.easyui.JsonRequest;
import com.mgicode.MainApplication;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
@RunWith(SpringRunner.class)
// 获取启动类，加载配置，确定装载 Spring 程序的装载方法，它回去寻找 主配置启动类（被 @SpringBootApplication 注解的）
@SpringBootTest(classes = MainApplication.class)
class ExportTemplateActionTest {

    @Autowired
    ExportTemplateAction exportTemplateAction;

    private MockHttpServletRequest request;

    private MockHttpServletResponse response;

    @Test
    void datalist() {
        Map<String,Object> map=new HashMap<>();
        map.put("id","2c9198326f7f636e016f7f64241d0001");
        JsonRequest jsonRequest=new JsonRequest(map);
        String res=exportTemplateAction.datalist(jsonRequest);
        System.out.print("exportTemplateAction---datalist---res:"+res);
    }

    @Test
    void pagedatalist() {
        Map<String,Object> map=new HashMap<>();
        map.put("commonTypeId","2c9198326f7ede5b016f7ee18c1c0001");
        map.put("type","TEMPLATEFORMAT_TXT");
        map.put("name","");
        JsonRequest jsonRequest=new JsonRequest(map);
        String res=exportTemplateAction.pagedatalist(jsonRequest);
        System.out.print("exportTemplateAction---pagedatalist---res:"+res);

    }

    @Test
    @Transactional
    void modefy() {

        Map<String,Object> map=new HashMap<>();
        map.put("commonTypeId","2c9198326f7ede5b016f7ee18c1c0001");
        map.put("type","TEMPLATEFORMAT_TXT");
        map.put("name","testName");
        map.put("code","testCode");
        map.put("path","/upload/2003241006357697139.txt");
        map.put("remarks","备注");
        map.put("sortedNum","9");
        map.put("id","e764000316ea41928f5af2d851903366");
        JsonRequest jsonRequest=new JsonRequest(map);
        String res=exportTemplateAction.modefy(jsonRequest);
        System.out.print("exportTemplateAction---modefy---res:"+res);
    }

    @Test
    @Transactional
    void modefyEmit() {
        Map<String,Object> map=new HashMap<>();
        map.put("commonTypeId","2c9198326f7ede5b016f7ee18c1c0001");
        map.put("type","TEMPLATEFORMAT_TXT");
        map.put("name","testName");
        map.put("code","testCode");
        map.put("path","/upload/2003241006357697139.txt");
        map.put("remarks","备注");
        map.put("sortedNum","9");
        map.put("id","e764000316ea41928f5af2d851903366");
        JsonRequest jsonRequest=new JsonRequest(map);
        String res=exportTemplateAction.modefyEmit(jsonRequest);
        System.out.print("exportTemplateAction---modefyEmit---res:"+res);
    }

    @Test
    @Transactional
    void del() {
        Map<String,Object> map=new HashMap<>();
        map.put("id","e764000316ea41928f5af2d851903366");
        JsonRequest jsonRequest=new JsonRequest(map);
        String res=exportTemplateAction.del(jsonRequest);
        System.out.print("exportTemplateAction---del---res:" + res);
    }

    @Test
    void getById() {
        Map<String,Object> map=new HashMap<>();
        map.put("id","e764000316ea41928f5af2d851903366");
        JsonRequest jsonRequest=new JsonRequest(map);
        String res=exportTemplateAction.getById(jsonRequest);
        System.out.print("exportTemplateAction---getById---res:" + res);
    }

    @Test
    void getTypeByDictId() {
        HashMap map=new HashMap (){{put("","");}};
        JsonRequest jsonRequest=new JsonRequest(map);
        String res=exportTemplateAction.getTypeByDictId(jsonRequest);
        System.out.print("exportTemplateAction---getTypeByDictId---res:" + res);
    }

    /**
     * 判断code是否重复
     */
    @Test
    void getCodeOr() {
        Map<String,Object> map=new HashMap<>();
        map.put("code","checkExport01");
        JsonRequest jsonRequest=new JsonRequest(map);
        String res=exportTemplateAction.getCodeOr(jsonRequest);
        System.out.print("exportTemplateAction---getCodeOr---res:" + res);
    }

    /**
     * 下载文件
     */
    @Test
    void findFileOrNo() {
        //创建request对象并设置字符编码
        request = new MockHttpServletRequest();
        request.setCharacterEncoding("UTF-8");
        request.setParameter("path","/upload/2003241022521324273.txt");
        request.setParameter("rootpaths","d:/mgicodeupload/chain");
        response=new MockHttpServletResponse();
        exportTemplateAction.findFileOrNo(request,response);
    }


}