package com.kingroad.brainui.enums;

import com.kingroad.brainui.constant.ElectromechanicalConstant;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Alec
 */
public enum VideoTypeEnum {

    /**
     * 监控资源枚举，分类（收费站，隧道，服务区，双隧道）
     */
    SQUARE("squareInResource,squareOutResource", "内外广场",ElectromechanicalConstant.VIDEO_TOLL),
    LANE("laneResource", "车道抓拍",ElectromechanicalConstant.VIDEO_TOLL),
    IN("overloadResource", "入口治超", ElectromechanicalConstant.VIDEO_TOLL),
    SENTRY("boxResource,boxAreaCode", "岗亭监控", ElectromechanicalConstant.VIDEO_TOLL),
    DN("upInResource,downInResource", "洞内", ElectromechanicalConstant.VIDEO_TUNNEL),
    DK("upOutResource,downOutResource", "洞口", ElectromechanicalConstant.VIDEO_TUNNEL),
    PDF("powerroomResource", "配电房", ElectromechanicalConstant.VIDEO_TUNNEL),
    OUTSIDE("outFieldResource", "外场", ElectromechanicalConstant.VIDEO_SERVICE),
    INSIDE("inFieldResource", "内场", ElectromechanicalConstant.VIDEO_SERVICE),
//    CROSS("gateOutResource,gateInResource", "出入口", ElectromechanicalConstant.VIDEO_SERVICE),
    CHARGE("chargePileResource", "充电桩", ElectromechanicalConstant.VIDEO_SERVICE),
    JYZ("gasStationResource", "加油站", ElectromechanicalConstant.VIDEO_SERVICE),
    DDN("inResource", "洞内", ElectromechanicalConstant.VIDEO_DOUBLE_TUNNEL),
    DDK("outResource", "洞口", ElectromechanicalConstant.VIDEO_DOUBLE_TUNNEL),
    DPDF("powerroomResource", "配电房", ElectromechanicalConstant.VIDEO_DOUBLE_TUNNEL)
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
