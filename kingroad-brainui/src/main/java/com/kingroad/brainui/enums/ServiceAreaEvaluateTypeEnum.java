package com.kingroad.brainui.enums;

import io.swagger.annotations.ApiModel;

/**
 * @author yf
 * @date 2021/12/17
 */
@ApiModel("满意度类型枚举")
public enum ServiceAreaEvaluateTypeEnum {

    satisfaction_1(1, 100, 100),
    satisfaction_2(2, 100, 95),
    satisfaction_3(3, 95, 90),
    satisfaction_4(4, 90, 85),
    satisfaction_5(5, 85, 0);

    private Integer type;

    private Integer maxSatisfaction;

    private Integer minSatisfaction;

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getMaxSatisfaction() {
        return maxSatisfaction;
    }

    public void setMaxSatisfaction(Integer maxSatisfaction) {
        this.maxSatisfaction = maxSatisfaction;
    }

    public Integer getMinSatisfaction() {
        return minSatisfaction;
    }

    public void setMinSatisfaction(Integer minSatisfaction) {
        this.minSatisfaction = minSatisfaction;
    }

    private ServiceAreaEvaluateTypeEnum(Integer type, Integer maxSatisfaction, Integer minSatisfaction) {
        this.type = type;
        this.maxSatisfaction = maxSatisfaction;
        this.minSatisfaction = minSatisfaction;
    }


    public static Integer getSatisfactionType(Integer satisfaction) {
        ServiceAreaEvaluateTypeEnum[] values = ServiceAreaEvaluateTypeEnum.values();
        for (ServiceAreaEvaluateTypeEnum evaluateTypeEnum : values) {
            if(satisfaction.equals(evaluateTypeEnum.maxSatisfaction) && satisfaction == 100){
                return evaluateTypeEnum.type;
            }
            if(satisfaction < evaluateTypeEnum.maxSatisfaction && satisfaction >= evaluateTypeEnum.minSatisfaction){
                return evaluateTypeEnum.type;
            }
            if(satisfaction < evaluateTypeEnum.maxSatisfaction && satisfaction < 85){
                return evaluateTypeEnum.type;
            }
        }
        return 0;
    }

}
