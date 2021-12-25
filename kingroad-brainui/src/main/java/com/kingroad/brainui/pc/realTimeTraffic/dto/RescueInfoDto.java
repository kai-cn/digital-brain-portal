package com.kingroad.brainui.pc.realTimeTraffic.dto;

import com.kingroad.brainui.api.rescue.dto.LineInfoDto;
import com.kingroad.brainui.api.rescue.dto.RescueCostDto;
import com.kingroad.brainui.api.rescue.dto.TrackDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@ApiModel(description = "工单信息")
public class RescueInfoDto {

	@ApiModelProperty("手机号")
	private String mobile;
	
	@ApiModelProperty("救援id")
	private String dispatchid;
	
	@ApiModelProperty("救援队伍人员名称")
	private String dispatchmembernames;
	
	@ApiModelProperty("事故人名称")
	private String dispatchvehiclename;
	
	@ApiModelProperty("事故位置纬度")
	private String latitude;
	
	@ApiModelProperty("事故位置经度")
	private String longitude;
	
	@ApiModelProperty("救援工单号")
	private String rescueno;
	
	@ApiModelProperty("申请救援时间")
	private String scheduletime;
	
	@ApiModelProperty("当前救援状态名称")
	private String statusname;
	
	@ApiModelProperty("轨迹信息")
	private List<TrackDto> track;
	
	@ApiModelProperty("救援队所在纬度")
	private String startLat;
	
	@ApiModelProperty("救援队所在经度")
	private String startLon;
	
	@ApiModelProperty("救援总耗时")
	private String totalTime;
	
	@ApiModelProperty("救援状态[0:接受 / 出发 / 途中, 1:到达 / 开始 / 撤离, 2:结束], 0: 显示距离及时间, 1:显示事故地点及按空中, 2:显示救援耗时")
	private Integer status;
	
	@ApiModelProperty("线路信息集")
	private List<LineInfoDto> polyline;
	
	@ApiModelProperty("与救援点相差的距离(Km)")
	private BigDecimal distance;
	
	@ApiModelProperty("抵达救援点所需时间")
	private String arriveTime;
	
	@ApiModelProperty("track数组下标")
	private int statusIndex;
	
	@ApiModelProperty("支付状态")
	private String paystatus;
	
	@ApiModelProperty("是否计算费用")
	private boolean cost;
	
	@ApiModelProperty("费用详情")
	private RescueCostDto rescueCost;
	
	@ApiModelProperty("是否评价")
	private boolean degree;
	
	@ApiModelProperty("事故位置")
	private String location;
	
	@ApiModelProperty("显示路线状态[0:正常, 1:显示被救援点, 2:显示救援点及被救援点]")
	private String showLineStatus;

	@ApiModelProperty("角度")
	private String angle;

	@ApiModelProperty("救援类型")
	private String name;

	@ApiModelProperty("发布单位")
	private String nickName;
}
