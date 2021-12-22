package com.kingroad.brainui.api.tVehicleWaste.dto;

import java.util.Date;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 数据添加DTO
 * @author Yan2020 <510857289@qq.com>
 * @date 2021年03月25日
 * @version X951代码生成器-Java基础模板2.0
 */
@Data
@ApiModel(description = "新增数据")
public class TVehicleWasteInsertDto {
	
	@NotEmpty
	@ApiModelProperty("车牌号")
	private String vlp;
	
	@NotNull
	@ApiModelProperty("车牌颜色:0-蓝色 1-黄色 2-黑色 3-白色 4-渐变绿色 5-黄绿双拼色 6-蓝白渐变色 7-临时牌照 9-未确定 11-绿色 12-红色")
	private Integer vlpc;
	
	@NotNull
	@ApiModelProperty("车型:1-一型客车 2-二型客车 3-三型客车 4-四型客车 11-一型货车 12-二型货车 13-三型货车 14-四型货车 15-五型货车 16-六型货车 21-一型专项作业车 22-二型专项作业车 23-三型专项作业车 24-四型专项作业车 25-五型专项作业车 26-六型专项作业车")
	private Integer vtype;
	
	@NotNull
	@ApiModelProperty("车种:0-普通 8-军警 10-紧急 14-车队（35号公告已定义） 21-绿通车 22-联合收割机 23-抢险救灾 24-Jl类型集装箱 25-大件运输 26-应急车 27-货车列车或半挂汽车列车 28-J2类型集装箱")
	private Integer vclass;
	
	@NotNull
	@ApiModelProperty("车辆轴数")
	private Integer axleCount;
	
	@NotNull
	@ApiModelProperty("总重(kg)")
	private Integer totalWeight;
	
	@NotNull
	@ApiModelProperty("额定总重(kg)")
	private Integer limitWeight;
	
	@NotEmpty
	@ApiModelProperty("入口站编号")
	private String enToll;
	
	@NotNull
	@ApiModelProperty("入口站车道编号")
	private Integer enTollLane;
	
	@NotNull
	@ApiModelProperty("入口时间")
	private Date enTime;
	
	@NotEmpty
	@ApiModelProperty("入口站HEX编码")
	private String enTollHex;
	
	@NotEmpty
	@ApiModelProperty("入口站名称")
	private String enTollName;
	
	@NotEmpty
	@ApiModelProperty("出口站编号")
	private String exToll;
	
	@NotNull
	@ApiModelProperty("出口站车道编号")
	private Integer exTollLane;
	
	@NotNull
	@ApiModelProperty("出口时间")
	private Date exTime;
	
	@NotEmpty
	@ApiModelProperty("出口站HEX编码")
	private String exTollHex;
	
	@NotEmpty
	@ApiModelProperty("出口站名称")
	private String exTollName;
	
	@NotNull
	@ApiModelProperty("平均车速(km/h)")
	private Double avgSpeed;
	
	@NotNull
	@ApiModelProperty("区间最高车速(km/h)")
	private Double maxSpeed;
	
	@NotNull
	@ApiModelProperty("区间最低车速(km/h)")
	private Double minSpeed;
	
	@NotNull
	@ApiModelProperty("应收金额(分)")
	private Integer payFee;
	
	@NotNull
	@ApiModelProperty("实收金额(分)")
	private Integer fee;
	
	@NotNull
	@ApiModelProperty("优惠金额(分)")
	private Integer discountFee;
	
	@NotNull
	@ApiModelProperty("行驶时长(分钟)")
	private Double totalDriveTime;
	
	@NotNull
	@ApiModelProperty("途径门架数量")
	private Integer gantryCount;
	
	@NotNull
	@ApiModelProperty("进入服务区次数")
	private Integer serviceCount;
	
	@NotNull
	@ApiModelProperty("服务区停留时长(分钟)")
	private Integer serviceTotalTime;
	
	@NotNull
	@ApiModelProperty("是否超速(0:否;1:是)")
	private Integer isSpeeding;
	
	@NotNull
	@ApiModelProperty("是否疲劳驾驶(0:否;1:是)")
	private Integer isFatigueDriving;
	
	@NotNull
	@ApiModelProperty("最长连续驾驶时长(分钟)")
	private Integer maxDriveTime;
	
	@NotNull
	@ApiModelProperty("当前连续驾驶时长(分钟)")
	private Integer currentDriveTime;
	
	@NotNull
	@ApiModelProperty("行驶里程(km)")
	private Double totalMileage;
	
}
