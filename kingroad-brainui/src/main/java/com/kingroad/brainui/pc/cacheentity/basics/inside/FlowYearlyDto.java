package com.kingroad.brainui.pc.cacheentity.basics.inside;

import com.kingroad.brainui.pc.cacheentity.basics.inside.inside.YearFlowDto;
import com.kingroad.brainui.tool.cache.anno.RedisCacheField;
import com.kingroad.brainui.tool.cache.enums.RedisCacheFieldTypeEnum;
import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "大屏全路网本年车流量内部类")
public class FlowYearlyDto {

    @RedisCacheField(type = RedisCacheFieldTypeEnum.LIST)
    private List<YearFlowDto> yearFlowDtos;
}
