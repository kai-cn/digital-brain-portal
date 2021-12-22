package com.mgicode.common.service.impl;

import com.mgicode.common.dao.ExcelMapper;
import com.mgicode.common.domain.ExcelDO;
import com.mgicode.common.domain.ListTemplate;
import com.mgicode.common.service.ExcelService;
import com.mgicode.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service
public class ExcelServiceImpl implements ExcelService {
    @Autowired
    ExcelMapper excelMapper;


    /*@Override
    public int count(String name, String num, String parentId) {
        return excelMapper.count(name, num, parentId);
    }

    @Override
    public void save(ExcelDO excelDO) {
        excelMapper.insert(excelDO);
    }*/
    static <T> List<List<T>> chopped(List<T> list, final int L) {
        List<List<T>> parts = new ArrayList<List<T>>();
        final int N = list.size();
        for (int i = 0; i < N; i += L) {
            parts.add(new ArrayList<T>(
                    list.subList(i, Math.min(N, i + L)))
            );
        }
        return parts;

    }

    @Override
    public void dealWbs(List<List<String>> list, Integer sheetNum) {
        String parentId = "0" ;
        int sort = sheetNum;
        for (List<String> row : list) {
            List<List<String>> twoList = chopped(row, 2);
            for (int i = 0; i < twoList.size(); i++) {
                int sourceType = 0;
                if (i < twoList.size() - 1) {
                    //如果后面的列为空，则 sourceType=1
                    if (twoList.get(i + 1).size() == 1 || StringUtils.isBlank(twoList.get(i + 1).get(0))) {
                        sourceType = 1;
                    }
                }
                if (i == twoList.size() - 1) {
                    //如果是最后一个，则 sourceType=1
                    sourceType = 1;
                    dealData(twoList.get(i), parentId, sourceType, sort, sheetNum);
                    parentId = "0" ;
                } else {
                    parentId = dealData(twoList.get(i), parentId, sourceType, sort, sheetNum);
                }

            }
            sort++;

        }
    }

    String dealData(List<String> list, String parentId, Integer sourceType, Integer sort, Integer epid) {
        if (list.size() == 2) {
            String num = list.get(0);
            String name = list.get(1);
            if (StringUtils.isBlank(num) || StringUtils.isBlank(name)) {
                return "0" ;
            }
            ExcelDO excelDO = excelMapper.get(name, num, parentId);
            if (excelDO != null) {
                //表示已经存在了
                return excelDO.getId();
            } else {
                String uuid = UUID.randomUUID().toString().replace("-", "");
                excelMapper.insert(new ExcelDO(uuid, epid, parentId, name, num, sourceType, sort));
                return uuid;
            }
        }
        return "0" ;
    }

    @Override
    public void dealList(List<List<String>> list) {
        int sort = 0;
        for (List<String> row : list) {
            ListTemplate listTemplate = excelMapper.getListTemplate(row.get(1));
            if (listTemplate != null) {
                boolean flag=false;
                if(!listTemplate.getDescription().equals(row.get(4))){
                    listTemplate.setDescription(listTemplate.getDescription()+row.get(4));
                    flag=true;
                }
                if(!listTemplate.getProjectContent().equals(row.get(5))){
                    listTemplate.setProjectContent(listTemplate.getProjectContent()+row.get(4));
                    flag=true;
                }
                if(flag){
                    excelMapper.updateListTemplate(listTemplate);
                }
            } else {
                String uuid = UUID.randomUUID().toString().replace("-", "");
                excelMapper.insertListTemplate(new ListTemplate(uuid, row.get(1), row.get(2), row.get(4), row.get(3), row.get(5), row.get(0), sort));
                sort++;
            }
        }
    }

    String dealListData(List<String> list, String parentId, Integer sourceType, Integer sort, Integer epid) {
        String num = list.get(0);
        String name = list.get(1);
        if (StringUtils.isBlank(num) || StringUtils.isBlank(name)) {
            return "0" ;
        }
        ExcelDO excelDO = excelMapper.get(name, num, parentId);
        if (excelDO != null) {
            //表示已经存在了
            return excelDO.getId();
        } else {
            String uuid = UUID.randomUUID().toString().replace("-", "");
            excelMapper.insert(new ExcelDO(uuid, epid, parentId, name, num, sourceType, sort));
            return uuid;
        }

    }
}
