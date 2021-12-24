package com.kingroad.brainui.enums;

import com.kingroad.brainui.constant.ElectromechanicalConstant;

import java.util.ArrayList;
import java.util.List;

public enum VideoTypeEnum {

    square("squareMonitorResource", "广场监控",ElectromechanicalConstant.VIDEO_TOLL),
    lane("laneMonitorResource", "车道抓拍",ElectromechanicalConstant.VIDEO_TOLL),
    IN("inMonitorResource", "入口治超", ElectromechanicalConstant.VIDEO_TOLL),
    DK("dk", "洞口", ElectromechanicalConstant.VIDEO_TUNNEL),
    DN("dn", "洞内", ElectromechanicalConstant.VIDEO_TUNNEL),
    PDF("pdf", "配电房", ElectromechanicalConstant.VIDEO_TUNNEL),
    OUTSIDE("outSquareMonitorResource", "外场", ElectromechanicalConstant.VIDEO_SERVICE),
    INSIDE("inSquareMonitorResource", "内场", ElectromechanicalConstant.VIDEO_SERVICE),
    CROSS("inMonitorResource,outMonitorResource", "出入口", ElectromechanicalConstant.VIDEO_SERVICE),
    JYZ("jyz", "加油站", ElectromechanicalConstant.VIDEO_SERVICE)
    ;

    private String typeKey;

    private String typeName;

    private String type;

    public String getTypeKey() {
        return typeKey;
    }

    public void setTypeKey(String typeKey) {
        this.typeKey = typeKey;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private VideoTypeEnum(String typeKey, String typeName, String type){
        this.typeKey = typeKey;
        this.typeName = typeName;
        this.type = type;
    }

    public static List<VideoTypeEnum> getByType(String type){
        List<VideoTypeEnum> list = new ArrayList<>();
        for(VideoTypeEnum videoTypeEnum :VideoTypeEnum.values()){
            if(videoTypeEnum.type.equals(type)){
                list.add(videoTypeEnum);
            }
        }
        return list;
    }

    public static VideoTypeEnum getVideoTypeEnumByTypeName(String typeName){
        for(VideoTypeEnum videoTypeEnum :VideoTypeEnum.values()){
            if(videoTypeEnum.typeName.equals(typeName)){
                return videoTypeEnum;
            }
        }
        return null;
    }

}
