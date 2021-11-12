package com.kingroad.brainui.phone.gantry.dto;

import java.util.List;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
@Data
@ApiModel(description = "异常车辆dto")
public class GantryCarInfoDto {

	@ApiModelProperty("当日车辆状况dto")
	private GantryCarDataDto carData;
	
	@ApiModelProperty("近一周大车小标折线信息")
	private SmallMarkDto smallMark;
	
	@ApiModelProperty("近一周uj折线信息")
	private CarUjDto ujCarInfo;
	
	@ApiModelProperty("近一周大车小标入口排名")
	private List<AbCarRankDto> abInSmallMark;
	
	@ApiModelProperty("近一周大车小标出口排名")
	private List<AbCarRankDto> abOutSmallMark;

	@ApiModelProperty("近一周u型车入口排名")
	private List<AbCarRankDto> abInCarU;
	
	@ApiModelProperty("近一周u型车出口排名")
	private List<AbCarRankDto> abOutCarU;

	@ApiModelProperty("近一周j型车入口排名")
	private List<AbCarRankDto> abInCarJ;
	
	@ApiModelProperty("近一周j型车出口排名")
	private List<AbCarRankDto> abOutCarJ;
}
