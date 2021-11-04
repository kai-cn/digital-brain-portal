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
package com.mgicode.examples.service.mybatis;
//
//import com.kuiren.common.page.Page;
//import com.kuiren.common.util.JdbcUtil;
//import com.kuiren.common.vo.KeyValue;
//import com.kuiren.common.vo.KeyValuePair;
//import com.kuiren.common.vo.PropertyQuery;
//import com.mgicode.examples.entity.TNChainMapNode01;
//import com.mgicode.examples.entity.TNChainNodeFly01;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.junit4.SpringRunner;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.util.*;
//
///**
// * 2020-03-17
// * 用于測試MybatisBaseService 中的基础方法
// */
//@RunWith(SpringRunner.class)
//// 获取启动类，加载配置，确定装载 Spring 程序的装载方法，它回去寻找 主配置启动类（被 @SpringBootApplication 注解的）
//@SpringBootTest
//// 让 JUnit 运行 Spring 的测试环境， 获得 Spring 环境的上下文的支持
//class IChainNodeFly01ServiceTest {
//    @Autowired
//    private IChainNodeFly01Service iChainNodeFly01Service;
//
//    @BeforeEach
//    void setUp() {
//
//        System.out.println("测试 MybatisBaseService 基础方法 开始");
//    }
//
//    @AfterEach
//    void tearDown() {
//        System.out.println("测试 MybatisBaseService 基础方法 结束");
//    }
//
//
//    @Test
//    @Transactional
//    void save() {
//        TNChainNodeFly01 tnChainNodeFly01 = new TNChainNodeFly01();
//        tnChainNodeFly01.setId(UUID.randomUUID().toString());
//        tnChainNodeFly01.setCreateTime(new Date());
//        tnChainNodeFly01.setCreateUser("wxw");
//        tnChainNodeFly01.setTraceDefId("traceDefId");
//        tnChainNodeFly01.setSrcId("srcId");
//        tnChainNodeFly01.setDestId("destId");
//        tnChainNodeFly01.setFlyCommStyle("flyCommStyle");
//        tnChainNodeFly01.setFlyStrongStyle("flyStrongStyle");
//        int i = iChainNodeFly01Service.save(tnChainNodeFly01);
//        System.out.println("测试 MybatisBaseService 基础方法 save 方法");
//    }
//
//    /*
//    该方法会忽略主键id导致异常
//     */
//    @Test
//    @Transactional
//    void saveList() {
//        TNChainNodeFly01 tnChainNodeFly01 = new TNChainNodeFly01();
//        tnChainNodeFly01.setId(UUID.randomUUID().toString());
//        tnChainNodeFly01.setCreateTime(new Date());
//        tnChainNodeFly01.setCreateUser("wxw");
//        tnChainNodeFly01.setTraceDefId("traceDefId");
//        tnChainNodeFly01.setSrcId("srcId");
//        tnChainNodeFly01.setDestId("destId");
//        tnChainNodeFly01.setFlyCommStyle("flyCommStyle");
//        tnChainNodeFly01.setFlyStrongStyle("flyStrongStyle");
//
//        TNChainNodeFly01 tnChainNodeFly02 = new TNChainNodeFly01();
//        tnChainNodeFly02.setId(UUID.randomUUID().toString());
//        tnChainNodeFly02.setCreateTime(new Date());
//        tnChainNodeFly02.setCreateUser("wxw02");
//        tnChainNodeFly02.setTraceDefId("traceDefId02");
//        tnChainNodeFly02.setSrcId("srcId02");
//        tnChainNodeFly02.setDestId("destId02");
//        tnChainNodeFly02.setFlyCommStyle("flyCommStyle02");
//        tnChainNodeFly02.setFlyStrongStyle("flyStrongStyle02");
//
//        List<TNChainNodeFly01> domains = new ArrayList<>();
//
//        domains.add(tnChainNodeFly01);
//        domains.add(tnChainNodeFly02);
//        iChainNodeFly01Service.insertDataList(domains);
//        System.out.println("测试 MybatisBaseService 基础方法 saveList 方法");
//    }
//
//    @Test
//    @Transactional
//    void update() {
//        TNChainNodeFly01 tnChainNodeFly01 = new TNChainNodeFly01();
//        tnChainNodeFly01.setId("f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        tnChainNodeFly01.setCreateTime(new Date());
//        tnChainNodeFly01.setCreateUser("wxw");
//        tnChainNodeFly01.setTraceDefId("traceDefId2");
//        tnChainNodeFly01.setSrcId("srcId2");
//        tnChainNodeFly01.setDestId("destId2");
//        tnChainNodeFly01.setFlyCommStyle("flyCommStyle2");
//        tnChainNodeFly01.setFlyStrongStyle("flyStrongStyle2");
//
//        int i = iChainNodeFly01Service.update(tnChainNodeFly01);
//        System.out.println("测试 MybatisBaseService 基础方法 update 方法");
//    }
//
//    /**
//     * updateMap(Map<String, Object> map, boolean camelCase)
//     */
//    @Test
//    @Transactional
//    void updateMap() {
//
//        Map<String, Object> camelMap = new HashMap<>();
//        camelMap.put(TNChainNodeFly01.Fields.idName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        camelMap.put(TNChainNodeFly01.Fields.traceDefIdName, "traceDefId2");
//        camelMap.put(TNChainNodeFly01.Fields.srcIdName, "srcId2");
//        camelMap.put(TNChainNodeFly01.Fields.destIdName, "destId2");
//        //更新部分字段
//        iChainNodeFly01Service.updateMap(camelMap, true);
//        camelMap.put(TNChainNodeFly01.Fields.flyCommStyleName, "flyCommStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.flyStrongStyleName, "flyStrongStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createTimeName, new Date());
//        camelMap.put(TNChainNodeFly01.Fields.createUserName, "wxw");
//        //updateMap 中 camelCase参数为true时，代表map中的key是驼峰格式，后续会把驼峰转换为表中真正的字段
//        iChainNodeFly01Service.updateMap(camelMap, true);
//
//        Map<String, Object> notCamelMap = new HashMap<>();
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.idName), "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.traceDefIdName), "traceDefId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.srcIdName), "srcId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.destIdName), "destId2");
//        //更新部分字段
//        iChainNodeFly01Service.updateMap(notCamelMap, false);
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyCommStyleName), "flyCommStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyStrongStyleName), "flyStrongStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createTimeName), new Date());
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createUserName), "wxw");
//        //updateMap 中 camelCase参数为 false 时，代表map中的key是 表中真正的字段
//        iChainNodeFly01Service.updateMap(notCamelMap, false);
//
//        System.out.println("测试 MybatisBaseService 基础方法 updateMap(Map<String, Object> map, boolean camelCase) 方法 ");
//    }
//
//    /**
//     * updateMap(String tableName, String idName, Map<String, Object> map, boolean camelCase)
//     */
//    @Test
//    @Transactional
//    void updateMap2() {
//
//        Map<String, Object> camelMap = new HashMap<>();
//        camelMap.put(TNChainNodeFly01.Fields.idName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        camelMap.put(TNChainNodeFly01.Fields.traceDefIdName, "traceDefId2");
//        camelMap.put(TNChainNodeFly01.Fields.srcIdName, "srcId2");
//        camelMap.put(TNChainNodeFly01.Fields.destIdName, "destId2");
//        //更新部分字段
//        iChainNodeFly01Service.updateMap(TNChainNodeFly01.Fields.tableName, TNChainNodeFly01.Fields.PkName, camelMap, true);
//        camelMap.put(TNChainNodeFly01.Fields.flyCommStyleName, "flyCommStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.flyStrongStyleName, "flyStrongStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createTimeName, new Date());
//        camelMap.put(TNChainNodeFly01.Fields.createUserName, "wxw");
//        //updateMap 中 camelCase参数为true时，代表map中的key是驼峰格式，后续会把驼峰转换为表中真正的字段
//        iChainNodeFly01Service.updateMap(TNChainNodeFly01.Fields.tableName, TNChainNodeFly01.Fields.PkName, camelMap, true);
//
//        Map<String, Object> notCamelMap = new HashMap<>();
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.idName), "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.traceDefIdName), "traceDefId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.srcIdName), "srcId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.destIdName), "destId2");
//        //更新部分字段
//        iChainNodeFly01Service.updateMap(TNChainNodeFly01.Fields.tableName, TNChainNodeFly01.Fields.PkName, notCamelMap, false);
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyCommStyleName), "flyCommStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyStrongStyleName), "flyStrongStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createTimeName), new Date());
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createUserName), "wxw");
//        //updateMap 中 camelCase参数为 false 时，代表map中的key是 表中真正的字段
//        iChainNodeFly01Service.updateMap(TNChainNodeFly01.Fields.tableName, TNChainNodeFly01.Fields.PkName, notCamelMap, false);
//
//        System.out.println("测试 MybatisBaseService 基础方法 updateMap(String tableName, String idName, Map<String, Object> map, boolean camelCase) 方法 ");
//    }
//
//
//    /**
//     * updateMap(Map<String, Object> map, KeyValuePair where, boolean props)
//     */
//    @Test
//    @Transactional
//    void updateMap3() {
//
//        KeyValuePair where = new KeyValuePair(TNChainNodeFly01.Fields.PkName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//
//        Map<String, Object> camelMap = new HashMap<>();
//        camelMap.put(TNChainNodeFly01.Fields.idName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        camelMap.put(TNChainNodeFly01.Fields.traceDefIdName, "traceDefId2");
//        camelMap.put(TNChainNodeFly01.Fields.srcIdName, "srcId2");
//        camelMap.put(TNChainNodeFly01.Fields.destIdName, "destId2");
//        //更新部分字段
//        iChainNodeFly01Service.updateMap(camelMap, where, true);
//        camelMap.put(TNChainNodeFly01.Fields.flyCommStyleName, "flyCommStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.flyStrongStyleName, "flyStrongStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createTimeName, new Date());
//        camelMap.put(TNChainNodeFly01.Fields.createUserName, "wxw");
//        //updateMap 中 camelCase参数为true时，代表map中的key是驼峰格式，后续会把驼峰转换为表中真正的字段
//        iChainNodeFly01Service.updateMap(camelMap, where, true);
//
//        Map<String, Object> notCamelMap = new HashMap<>();
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.idName), "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.traceDefIdName), "traceDefId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.srcIdName), "srcId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.destIdName), "destId2");
//        //更新部分字段
//        iChainNodeFly01Service.updateMap(notCamelMap, where, false);
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyCommStyleName), "flyCommStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyStrongStyleName), "flyStrongStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createTimeName), new Date());
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createUserName), "wxw");
//        //updateMap 中 camelCase参数为 false 时，代表map中的key是 表中真正的字段
//        iChainNodeFly01Service.updateMap(notCamelMap, where, false);
//
//        System.out.println("测试 MybatisBaseService 基础方法 updateMap(Map<String, Object> map, KeyValuePair where, boolean props) 方法 ");
//    }
//
//    @Test
//    @Transactional
//    void updateList() {
//        TNChainNodeFly01 tnChainNodeFly01 = new TNChainNodeFly01();
//        tnChainNodeFly01.setId("f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        tnChainNodeFly01.setCreateTime(new Date());
//        tnChainNodeFly01.setCreateUser("wxw");
//        tnChainNodeFly01.setTraceDefId("traceDefId2");
//        tnChainNodeFly01.setSrcId("srcId2");
//        tnChainNodeFly01.setDestId("destId2");
//        tnChainNodeFly01.setFlyCommStyle("flyCommStyle2");
//        tnChainNodeFly01.setFlyStrongStyle("flyStrongStyle2");
//
//        TNChainNodeFly01 tnChainNodeFly02 = new TNChainNodeFly01();
//        tnChainNodeFly02.setId("86b1d73f-d096-4477-9554-45f8be34eaca");
//        tnChainNodeFly02.setCreateTime(new Date());
//        tnChainNodeFly02.setCreateUser("wxw3");
//        tnChainNodeFly02.setTraceDefId("traceDefId3");
//        tnChainNodeFly02.setSrcId("srcId3");
//        tnChainNodeFly02.setDestId("destId3");
//        tnChainNodeFly02.setFlyCommStyle("flyCommStyle3");
//        tnChainNodeFly02.setFlyStrongStyle("flyStrongStyle3");
//
//        List<TNChainNodeFly01> domains = new ArrayList<>();
//        domains.add(tnChainNodeFly01);
//        domains.add(tnChainNodeFly02);
//        int i = iChainNodeFly01Service.updateList(domains);
//        System.out.println("测试 MybatisBaseService 基础方法 updateList 方法");
//    }
//
//    /**
//     * updateListMap(List<Map<String, Object>> list, boolean camelCase)
//     */
//    @Test
//    @Transactional
//    void updateListMap() {
//        List<Map<String, Object>> camelList = new ArrayList<>();
//        Map<String, Object> camelMap = new HashMap<>();
//        camelMap.put(TNChainNodeFly01.Fields.idName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        camelMap.put(TNChainNodeFly01.Fields.traceDefIdName, "traceDefId2");
//        camelMap.put(TNChainNodeFly01.Fields.srcIdName, "srcId2");
//        camelMap.put(TNChainNodeFly01.Fields.destIdName, "destId2");
//        //更新一部分字段
//        iChainNodeFly01Service.updateListMap(camelList, true);
//        camelMap.put(TNChainNodeFly01.Fields.flyCommStyleName, "flyCommStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.flyStrongStyleName, "flyStrongStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createTimeName, new Date());
//        camelMap.put(TNChainNodeFly01.Fields.createUserName, "wxw");
//        camelList.add(camelMap);
//        //updateMap 中 camelCase参数为true时，代表map中的key是驼峰格式，后续会把驼峰转换为表中真正的字段
//        iChainNodeFly01Service.updateListMap(camelList, true);
//
//        List<Map<String, Object>> notCamelList = new ArrayList<>();
//        Map<String, Object> notCamelMap = new HashMap<>();
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.idName), "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.traceDefIdName), "traceDefId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.srcIdName), "srcId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.destIdName), "destId2");
//        //更新一部分字段
//        iChainNodeFly01Service.updateListMap(notCamelList, false);
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyCommStyleName), "flyCommStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyStrongStyleName), "flyStrongStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createTimeName), new Date());
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createUserName), "wxw");
//        notCamelList.add(notCamelMap);
//        //updateMap 中 camelCase参数为 false 时，代表map中的key是 表中真正的字段
//        iChainNodeFly01Service.updateListMap(notCamelList, false);
//
//        System.out.println("测试 MybatisBaseService 基础方法 updateListMap(List<Map<String, Object>> list, boolean camelCase) 方法 ");
//    }
//
//    /**
//     * updateListMap(String tableName, String idName, List<Map<String, Object>> list, boolean camelCase)
//     */
//    @Test
//    @Transactional
//    void updateListMap2() {
//        List<Map<String, Object>> camelList = new ArrayList<>();
//        Map<String, Object> camelMap = new HashMap<>();
//        camelMap.put(TNChainNodeFly01.Fields.idName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        camelMap.put(TNChainNodeFly01.Fields.traceDefIdName, "traceDefId2");
//        camelMap.put(TNChainNodeFly01.Fields.srcIdName, "srcId2");
//        camelMap.put(TNChainNodeFly01.Fields.destIdName, "destId2");
//        camelMap.put(TNChainNodeFly01.Fields.flyCommStyleName, "flyCommStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.flyStrongStyleName, "flyStrongStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createTimeName, new Date());
//        camelMap.put(TNChainNodeFly01.Fields.createUserName, "wxw");
//        camelList.add(camelMap);
//        //updateMap 中 camelCase参数为true时，代表map中的key是驼峰格式，后续会把驼峰转换为表中真正的字段
//        iChainNodeFly01Service.updateListMap(TNChainNodeFly01.Fields.tableName, TNChainNodeFly01.Fields.PkName, camelList, true);
//
//        List<Map<String, Object>> notCamelList = new ArrayList<>();
//        Map<String, Object> notCamelMap = new HashMap<>();
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.idName), "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.traceDefIdName), "traceDefId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.srcIdName), "srcId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.destIdName), "destId2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyCommStyleName), "flyCommStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.flyStrongStyleName), "flyStrongStyle2");
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createTimeName), new Date());
//        notCamelMap.put(TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.createUserName), "wxw");
//        notCamelList.add(notCamelMap);
//        //updateMap 中 camelCase参数为 false 时，代表map中的key是 表中真正的字段
//        iChainNodeFly01Service.updateListMap(TNChainNodeFly01.Fields.tableName, TNChainNodeFly01.Fields.PkName, notCamelList, false);
//
//        System.out.println("测试 MybatisBaseService 基础方法 updateListMap(String tableName, String idName, List<Map<String, Object>> list, boolean camelCase) 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void updateProp() {
//        //根据主键更新一个字段
//        iChainNodeFly01Service.updateProp(TNChainNodeFly01.Fields.traceDefIdName,
//                "traceDefId-updated",
//                TNChainNodeFly01.Fields.PkName,
//                "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//
//        //根据创建人更新一个字段
//        iChainNodeFly01Service.updateProp(TNChainNodeFly01.Fields.srcIdName,
//                "srcId-updated",
//                TNChainNodeFly01.Fields.createUserName,
//                "wxw");
//        System.out.println("测试 MybatisBaseService 基础方法  updateProp 方法 ");
//    }
//
//    /**
//     * 根据单个条件更新表
//     */
//    @Test
//    @Transactional
//    void updateProps() {
//        Map<String, Object> camelMap = new HashMap<>();
//        camelMap.put(TNChainNodeFly01.Fields.traceDefIdName, "traceDefId2");
//        camelMap.put(TNChainNodeFly01.Fields.srcIdName, "srcId2");
//        camelMap.put(TNChainNodeFly01.Fields.destIdName, "destId2");
//        //根据创建人字段更新部分表字段
//        iChainNodeFly01Service.updateProps(camelMap, TNChainNodeFly01.Fields.createUserName, "wxw");
//        camelMap.put(TNChainNodeFly01.Fields.flyCommStyleName, "flyCommStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createTimeName, new Date());
//        camelMap.put(TNChainNodeFly01.Fields.flyStrongStyleName, "flyStrongStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createUserName, "wxw");
//        //根据创建人字段更新全部表字段
//        iChainNodeFly01Service.updateProps(camelMap, TNChainNodeFly01.Fields.PkName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        System.out.println("测试 MybatisBaseService 基础方法  updateProps 方法 ");
//    }
//
//    /**
//     * 根据多个条件更新表
//     */
//    @Test
//    @Transactional
//    void updateAndProps() {
//        KeyValuePair where = new KeyValuePair(TNChainNodeFly01.Fields.PkName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        KeyValuePair where2 = new KeyValuePair(TNChainNodeFly01.Fields.createUserName, "wxw");
//        KeyValuePair where3 = new KeyValuePair(TNChainNodeFly01.Fields.srcIdName, "srcId");
//        Map<String, Object> camelMap = new HashMap<>();
//        camelMap.put(TNChainNodeFly01.Fields.traceDefIdName, "traceDefId2");
//        camelMap.put(TNChainNodeFly01.Fields.destIdName, "destId2");
//        //单个条件更新表
//        iChainNodeFly01Service.updateAndProps(camelMap, where);
//        camelMap.put(TNChainNodeFly01.Fields.srcIdName, "srcId2");
//        camelMap.put(TNChainNodeFly01.Fields.flyCommStyleName, "flyCommStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createTimeName, new Date());
//        camelMap.put(TNChainNodeFly01.Fields.flyStrongStyleName, "flyStrongStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createUserName, "wxw");
//        //多个条件更新表
//        iChainNodeFly01Service.updateAndProps(camelMap, where2, where3);
//        System.out.println("测试 MybatisBaseService 基础方法  updateAndProps 方法 ");
//    }
//
//    /**
//     * camelMap 不能为空
//     */
//    @Test
//    @Transactional
//    void updateMultiProps() {
//        PropertyQuery where = new PropertyQuery(TNChainNodeFly01.Fields.PkName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        PropertyQuery where2 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "wxw");
//        PropertyQuery where3 = new PropertyQuery(TNChainNodeFly01.Fields.srcIdName, "srcId");
//        Map<String, Object> camelMap = new HashMap<>();
//        camelMap.put(TNChainNodeFly01.Fields.traceDefIdName, "traceDefId2");
//        //单个条件 更新一个字段
//        iChainNodeFly01Service.updateMultiProps(camelMap, where);
//        camelMap.put(TNChainNodeFly01.Fields.srcIdName, "srcId2");
//        camelMap.put(TNChainNodeFly01.Fields.destIdName, "destId2");
//        //单个条件 更新两个字段
//        iChainNodeFly01Service.updateMultiProps(camelMap, where);
//        camelMap.put(TNChainNodeFly01.Fields.flyCommStyleName, "flyCommStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createTimeName, new Date());
//        camelMap.put(TNChainNodeFly01.Fields.flyStrongStyleName, "flyStrongStyle2");
//        camelMap.put(TNChainNodeFly01.Fields.createUserName, "wxw");
//        //单个条件 更新全部字段
//        iChainNodeFly01Service.updateMultiProps(camelMap, where);
//        //用多个条件 更新全部字段
//        iChainNodeFly01Service.updateMultiProps(camelMap, where2, where3);
//        System.out.println("测试 MybatisBaseService 基础方法  updateAndProps 方法 ");
//    }
//
//    /**
//     * 通过主键刪除
//     */
//    @Test
//    @Transactional
//    void delete() {
//        TNChainNodeFly01 tnChainNodeFly01 =
//                new TNChainNodeFly01("f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        iChainNodeFly01Service.delete(tnChainNodeFly01);
//        System.out.println("测试 MybatisBaseService 基础方法  delete 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void deleteById() {
//        iChainNodeFly01Service.deleteById("f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        System.out.println("测试 MybatisBaseService 基础方法  deleteById 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void deleteByIds() {
//        String ids = "86b1d73f-d096-4477-9554-45f8be34eaca,f437f658-77d6-41c1-a04e-c9e1d9ed6b93";
//        iChainNodeFly01Service.deleteByIds(ids);
//        System.out.println("测试 MybatisBaseService 基础方法  deleteByIds 方法 ");
//    }
//
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void deleteList() {
//        TNChainNodeFly01 tnChainNodeFly01 = new TNChainNodeFly01("f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        TNChainNodeFly01 tnChainNodeFly02 = new TNChainNodeFly01("86b1d73f-d096-4477-9554-45f8be34eaca");
//        iChainNodeFly01Service.deleteList(new ArrayList() {{
//            add(tnChainNodeFly01);
//            add(tnChainNodeFly02);
//        }});
//        System.out.println("测试 MybatisBaseService 基础方法  deleteList 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void deleteByProp() {
//        //根据主键id删除
//        iChainNodeFly01Service.deleteByProp(TNChainNodeFly01.Fields.PkName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        //根据其他条件删除
//        iChainNodeFly01Service.deleteByProp(TNChainNodeFly01.Fields.createUserName, "wxw");
//        System.out.println("测试 MybatisBaseService 基础方法  deleteByProp 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void deleteByWhere() {
//        //根据id删除
//        String sql = "id='f437f658-77d6-41c1-a04e-c9e1d9ed6b93'";
//        iChainNodeFly01Service.deleteByWhere(sql);
//
//        //根据其他条件删除
//        sql = "create_user='wxw' and src_id='srcId'";
//        iChainNodeFly01Service.deleteByWhere(sql);
//        System.out.println("测试 MybatisBaseService 基础方法  deleteByWhere 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findById() {
//        String id = "86b1d73f-d096-4477-9554-45f8be34eaca";
//        TNChainNodeFly01 tnChainNodeFly01 = iChainNodeFly01Service.findById(id);
//        System.out.println(tnChainNodeFly01.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findById 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findByPK() {
//        String id = "86b1d73f-d096-4477-9554-45f8be34eaca";
//        TNChainNodeFly01 tnChainNodeFly01 = iChainNodeFly01Service.findByPK(id);
//        System.out.println(tnChainNodeFly01.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findByPK 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findList() {
//        List<TNChainNodeFly01> list = iChainNodeFly01Service.findList();
//        System.out.println(list.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findList 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findListByIds() {
//        String ids = "86b1d73f-d096-4477-9554-45f8be34eaca,f437f658-77d6-41c1-a04e-c9e1d9ed6b93";
//        List<TNChainNodeFly01> list = iChainNodeFly01Service.findListByIds(ids);
//        System.out.println(list.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findList 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findByProp() {
//        TNChainNodeFly01 tnChainNodeFly01 = iChainNodeFly01Service.findByProp(TNChainNodeFly01.Fields.PkName, "86b1d73f-d096-4477-9554-45f8be34eaca");
//        System.out.println(tnChainNodeFly01.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findByProp 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findMapByProps() {
//        List<String> selProps = new ArrayList<String>() {{
//            add(TNChainNodeFly01.Fields.PkName);
//            add(TNChainNodeFly01.Fields.traceDefIdName);
//            add(TNChainNodeFly01.Fields.srcIdName);
//            add(TNChainNodeFly01.Fields.destIdName);
//            add(TNChainNodeFly01.Fields.createTimeName);
//            add(TNChainNodeFly01.Fields.flyStrongStyleName);
//            add(TNChainNodeFly01.Fields.createUserName);
//            add(TNChainNodeFly01.Fields.flyCommStyleName);
//        }};
//
//        PropertyQuery where1 = new PropertyQuery(TNChainNodeFly01.Fields.PkName, "86b1d73f-d096-4477-9554-45f8be34eaca");
//        PropertyQuery where2 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "!=", "test", "or");
//
//        Map<String, Object> tnChainNodeFly01 = iChainNodeFly01Service.findMapByProps(selProps, where1, where2);
//        System.out.println(tnChainNodeFly01.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findMapByProps 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findMapByProp() {
//        List<String> selProps = new ArrayList<String>() {{
//            add(TNChainNodeFly01.Fields.PkName);
//            add(TNChainNodeFly01.Fields.traceDefIdName);
//            add(TNChainNodeFly01.Fields.srcIdName);
//            add(TNChainNodeFly01.Fields.destIdName);
//            add(TNChainNodeFly01.Fields.createTimeName);
//            add(TNChainNodeFly01.Fields.flyStrongStyleName);
//            add(TNChainNodeFly01.Fields.createUserName);
//            add(TNChainNodeFly01.Fields.flyCommStyleName);
//        }};
//
//        Map<String, Object> tnChainNodeFly01 = iChainNodeFly01Service.findMapByProp(selProps, TNChainNodeFly01.Fields.PkName, "86b1d73f-d096-4477-9554-45f8be34eaca");
//        System.out.println(tnChainNodeFly01.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findMapByProp 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findListMapByProps() {
//        List<String> selProps = new ArrayList<String>() {{
//            add(TNChainNodeFly01.Fields.PkName);
//            add(TNChainNodeFly01.Fields.traceDefIdName);
//            add(TNChainNodeFly01.Fields.srcIdName);
//            add(TNChainNodeFly01.Fields.destIdName);
//            add(TNChainNodeFly01.Fields.createTimeName);
//            add(TNChainNodeFly01.Fields.flyStrongStyleName);
//            add(TNChainNodeFly01.Fields.createUserName);
//            add(TNChainNodeFly01.Fields.flyCommStyleName);
//        }};
//
//        List<KeyValue> orders = new ArrayList() {{
//            add(new KeyValue(TNChainNodeFly01.Fields.PkName, "desc"));
//        }};
//
//        PropertyQuery where1 = new PropertyQuery(TNChainNodeFly01.Fields.PkName, "86b1d73f-d096-4477-9554-45f8be34eaca");
//        PropertyQuery where2 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "!=", "test", "or");
//
//
//        List<Map<String, Object>> list = iChainNodeFly01Service.findListMapByProps(selProps, 10, orders, where1, where2);
//        System.out.println(list.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findListMapByProps 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findListMapBySql() {
//        // TODO: 2020/3/17
//        System.out.println("测试 MybatisBaseService 基础方法  findListMapBySql 方法 ");
//    }
//
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findListByProp() {
//        List<TNChainNodeFly01> tnChainNodeFly01 = iChainNodeFly01Service.findListByProp(TNChainNodeFly01.Fields.createUserName, "wxw");
//        System.out.println(tnChainNodeFly01.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findListByProp 方法 ");
//    }
//
//    /**
//     *
//     */
//    @Test
//    @Transactional
//    void findListByProps() {
//        List<KeyValue> orders = new ArrayList() {{
//            add(new KeyValue(TNChainNodeFly01.Fields.PkName, "desc"));
//        }};
//        PropertyQuery where1 = new PropertyQuery(TNChainNodeFly01.Fields.PkName, "86b1d73f-d096-4477-9554-45f8be34eaca");
//        PropertyQuery where2 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "wxw");
//        PropertyQuery where3 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "!=", "createUser");
//        PropertyQuery where4 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "!=", "createUser", "or");
//
//        List<TNChainNodeFly01> list = iChainNodeFly01Service.findListByProps(10,
//                orders,
//                where1,
//                where2);
//        System.out.println("测试 两个where条件  and =：" + list.size());
//
//        list = iChainNodeFly01Service.findListByProps(10,
//                orders,
//                where3);
//        System.out.println("测试 一个where条件：" + list.size());
//
//        //PropertyQuery 对象在查询后，会把name修改为数据库字段，所以每次查询确保PropertyQuery是新对象
//        where2 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "wxw");
//        list = iChainNodeFly01Service.findListByProps(10,
//                orders,
//                where2,
//                where4);
//        System.out.println("测试 两个where条件 or !=：" + list.size());
//
//        where2 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "wxw");
//        where4 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "!=", "createUser", "or");
//        List<TNChainNodeFly01> list2 = iChainNodeFly01Service.findListByProps(10,
//                orders,
//                where2,
//                where4);
//        System.out.println("测试 两个where条件 and !=：" + list2.toString());
//
//        System.out.println("测试 MybatisBaseService 基础方法  findListByProps 方法 ");
//    }
//
//    /**
//     * 根据实体搜索列表
//     * List<T> findList(T entity);
//     */
//    @Test
//    @Transactional
//    void findList2() {
//
//        TNChainNodeFly01 tnChainNodeFly01 = new TNChainNodeFly01();
//        tnChainNodeFly01.setSrcId("scrId");
//        tnChainNodeFly01.setCreateUser("wxw");
//        List<TNChainNodeFly01> list = iChainNodeFly01Service.findList(tnChainNodeFly01);
//        System.out.println(list.toString());
//        tnChainNodeFly01.setCreateUser("createUser");
//        list = iChainNodeFly01Service.findList(tnChainNodeFly01);
//        System.out.println(list.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  List<T> findList(T entity); 方法 ");
//    }
//
//    /**
//     * 根据条件搜索分页
//     * int page
//     * int size
//     * Map<String, Object> props
//     */
//    @Test
//    @Transactional
//    void findPageByProps() {
//        int pageNum = 1;
//        int size = 20;
//        Map<String, Object> props = new HashMap<>();
//        props.put("createUser", "wxw");
//        Page<TNChainNodeFly01> page = iChainNodeFly01Service.findPageByProps(pageNum, size, props);
//        System.out.println("test1:" + page.getResult().toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findPageByProps 方法 ");
//    }
//
//    /**
//     * 根据实体搜索分页
//     * int page
//     * int size
//     * T entity
//     */
//    @Test
//    @Transactional
//    void findPageByEntity() {
//        int pageNum = 1;
//        int size = 20;
//        TNChainNodeFly01 tnChainNodeFly01 = new TNChainNodeFly01();
//        tnChainNodeFly01.setCreateUser("wxw");
//
//        TNChainMapNode01 dest = new TNChainMapNode01();
//        dest.setId("d53228b6-6a49-11ea-912d-f0def1da7b04");
//
//        tnChainNodeFly01.setDest(dest);
//
//        Page<TNChainNodeFly01> page = iChainNodeFly01Service.findPageByEntity(pageNum, size, tnChainNodeFly01);
//        System.out.println("test1:" + page.getResult().toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findPageByEntity 方法 ");
//    }
//
//    /**
//     * 根据page搜索分页
//     * int page
//     * int size
//     * T entity
//     */
//    @Test
//    @Transactional
//    void findPageByPage() {
//        int pageNum = 1;
//        int size = 20;
//        TNChainNodeFly01 tnChainNodeFly01 = new TNChainNodeFly01();
//        tnChainNodeFly01.setCreateUser("wxw");
//
//        TNChainMapNode01 dest = new TNChainMapNode01();
//        dest.setId("d53228b6-6a49-11ea-912d-f0def1da7b04");
//
//        tnChainNodeFly01.setDest(dest);
//
//        Page<TNChainNodeFly01> param = new Page<>(size);
//        param.setPageNo(pageNum);
//        param.setMeta(JdbcUtil.distill(tnChainNodeFly01));
//        Page<TNChainNodeFly01> page = iChainNodeFly01Service.findPageByPage(param);
//        System.out.println("test1:" + page.getResult().toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findPageByPage 方法 ");
//    }
//
//    /**
//     * 根据sql搜索分页
//     * int page
//     * int size
//     * T entity
//     */
//    @Test
//    @Transactional
//    void findPageBySql() {
//        String sql= "select t.* from xt_dict t where name like '%"
//                + "二维码"
//                + "%' and  dict_type_id='POSITIONLIB' and id  in (select pos_lib from org_role_position_lib where role_id='"
//                + "002" + "' )";
//        Page<Map<String,Object>> page=iChainNodeFly01Service.findPageBySql(sql,null,0,20);
//        System.out.println("res: "+page.toString());
//        System.out.println("测试 MybatisBaseService 基础方法  findPageBySql 方法 ");
//    }
//
//    /**
//     * 根据sql搜索分页
//     * int page
//     * int size
//     * T entity
//     */
//    @Test
//    @Transactional
//    void findBySql() {
//        String sql = "select ac.* from ac_chain_node_fly01 ac " +
//                "inner join ac_chain_map_node01 dest on ac.dest_id = dest.id " +
//                "WHERE 1= 1 and dest.id =  'd53228b6-6a49-11ea-912d-f0def1da7b04' and ac.create_user = 'wxw' limit 0, 10";
//        List<Map<String, Object>> list = iChainNodeFly01Service.findBySql(sql);
//        System.out.println("测试 MybatisBaseService 基础方法  findBySql 方法 ");
//    }
//
//
//    /**
//     * 根据条件查询总数
//     */
//    @Test
//    @Transactional
//    void countByProps() {
//        PropertyQuery where = new PropertyQuery(TNChainNodeFly01.Fields.PkName, "f437f658-77d6-41c1-a04e-c9e1d9ed6b93");
//        PropertyQuery where2 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "wxw");
//        PropertyQuery where3 = new PropertyQuery(TNChainNodeFly01.Fields.srcIdName, "srcId");
//
//        long count = iChainNodeFly01Service.countByProps(where);
//        System.out.println("count1:" + count);
//        count = iChainNodeFly01Service.countByProps(where2, where3);
//        System.out.println("count2:" + count);
//        System.out.println("测试 MybatisBaseService 基础方法  countByProps 方法 ");
//    }
//
//    /**
//     * 根据sql搜索分页
//     * int page
//     * int size
//     * T entity
//     */
//    @Test
//    @Transactional
//    void delBySql() {
//        String sql = "delete from ac_chain_node_fly01   " +
//                "WHERE id =  'd53228b6-6a49-11ea-912d-f0def1da7b04' ";
//         iChainNodeFly01Service.delBySql(sql);
//        System.out.println("测试 MybatisBaseService 基础方法  delBySql 方法 ");
//    }
//
//
//    /**
//     * 根据sql搜索分页
//     * int page
//     * int size
//     * T entity
//     */
//    @Test
//    @Transactional
//    void updateBySql() {
//        String sql = "update ac_chain_node_fly01   " +
//                "set dest_id = 'd53228b6-6a49-11ea-912d-f0def1da7b04' " +
//                "WHERE id =  'f437f658-77d6-41c1-a04e-c9e1d9ed6b93' and  create_user = 'wxw' ";
//        iChainNodeFly01Service.updateBySql(sql);
//        System.out.println("测试 MybatisBaseService 基础方法  updateBySql 方法 ");
//    }
//
//    /**
//     * 根据树状关系查找所有相关的数据列表
//     * String id 节点的 数据库 字段名
//     * String pid 上级节点的 数据库 字段名
//     * boolean containSelf 是否包含自己  目前未实现。。。
//     * String pidvalue 最上级的值
//     *
//     */
//    @Test
//    @Transactional
//    void getTreeData() {
//        try {
//            List<TNChainNodeFly01> list = iChainNodeFly01Service.getTreeData(
//                    TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.idName),
//                    TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.destIdName),
//                    Boolean.TRUE,
//                    "destId");
//            System.out.println("treeData---containSelf:" + list.size());
//
//             list = iChainNodeFly01Service.getTreeData(
//                    TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.idName),
//                    TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.destIdName),
//                    Boolean.FALSE,
//                    "destId");
//            System.out.println("treeData---NOT containSelf:" + list.size());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        System.out.println("测试 MybatisBaseService 基础方法  getTreeData 方法 ");
//    }
//
//    /**
//     * 根据树状关系查找所有相关的数据列表
//     * String id 节点的 数据库 字段名
//     * String pid 上级节点的 数据库 字段名
//     * boolean containSelf 是否包含自己  目前未实现。。。
//     * String pidvalue 最上级的值
//     * childrenName 子集合字段的名称，一般为children 对象中必须包含 children字段
//     */
//    @Test
//    @Transactional
//    void getNestedTreeData() {
//        try {
//            List<TNChainNodeFly01> list = iChainNodeFly01Service.getNestedTreeData(
//                    TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.idName),
//                    TNChainNodeFly01.Fields.getColName(TNChainNodeFly01.Fields.destIdName),
//                    "children",
//                    Boolean.TRUE,
//                    "destId");
//            System.out.println("treeData--:" + list.size());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        System.out.println("测试 MybatisBaseService 基础方法  getNestedTreeData 方法 ");
//    }
//
//    /**
//     *
//     * String[] nestedChildrenTableNames 表示每一级的表名
//     * PropertyQuery 搜索的条件
//     */
//    @Test
//    @Transactional
//    void getMutilNestedTree() {
//        try {
//            PropertyQuery where = new PropertyQuery(TNChainNodeFly01.Fields.PkName, "86b1d73f-d096-4477-9554-45f8be34eaca");
//            PropertyQuery where2 = new PropertyQuery(TNChainNodeFly01.Fields.createUserName, "createUser");
//
//
//            String[] nestedChildrenTableNames=new String[]{"ac_chain_node01","ac_chain_map_node01"};
//            List<Map<String, Object>> list = iChainNodeFly01Service.getMutilNestedTree(nestedChildrenTableNames,where,where2);
//            System.out.println("MutilNestedTree--:" + list.toString());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        System.out.println("测试 MybatisBaseService 基础方法  getMutilNestedTree 方法 ");
//    }
//
//
//
//
//}