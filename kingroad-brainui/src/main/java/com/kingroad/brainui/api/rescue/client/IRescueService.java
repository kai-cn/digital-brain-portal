package com.kingroad.brainui.api.rescue.client;

import com.dtflys.forest.annotation.Body;
import com.dtflys.forest.annotation.Headers;
import com.dtflys.forest.annotation.Post;

/**
 * 救援API服务
 * 
 * @author waltfe
 * @create 2021年4月1日
 */
public interface IRescueService {

	/**
	 * 获取驻点工作状态
	 * 
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/getPointInfo", contentType = "text/plain")
	public String getPointInfo(@Body String body);

	/**
	 * 获取工单列表
	 * 
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/getRescueList", contentType = "text/plain", timeout = 5000)
	public String getRescueList(@Body String body);

	/**
	 * 获取工单详情
	 * 
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/getRescueInfo", contentType = "text/plain")
	public String getRescueInfo(@Body String body);

	/**
	 * 工单提交
	 * 
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/onSave", contentType = "text/plain", timeout = 5000)
	public String onSave(@Body String body);
	
	/**
	 * 获取地图工单数据
	 * 
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/getTaskRescueData", contentType = "text/plain")
	public String getTaskRescueData(@Body String body);

	/**
	 * 上传经纬度获取位置信息
	 *
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/llToPositionInfo", contentType = "text/plain")
	public String llToPositionInfo(@Body String body);

	/**
	 * 查询工单费用
	 *
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/getRescueCost", contentType = "text/plain")
	public String getRescueCost(@Body String body);
	
	/**
	 * 支付成功通知
	 * @param body
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/paymentCallback", contentType = "text/plain")
	public String paymentCallback(@Body String body);
	
	/**
	 * 申请退款
	 * @param body
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/applyRefund", contentType = "text/plain")
	public String applyRefund(@Body String body);
	
	/**
	 * 退款申请审核结果
	 * @param body
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/applyRefund", contentType = "text/plain")
	public String getApplyRefundVerify(@Body String body);
	
	/**
	 * 退款成功通知
	 * @param body
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/refundNotic", contentType = "text/plain")
	public String refundNotic(@Body String body);
	
	/**
	 * 获取所有进行中的工单列表
	 * @param body
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/getAllRescueList", contentType = "text/plain")
	public String getAllRescueList(@Body String body);
	
	/**
	 * 所有进行工单列表中进入工单详情
	 * @param body
	 * @return
	 */
	@Headers({ "Connection:close"})
	@Post(url = "${rescueUrl}/getRescueInfoV1", contentType = "text/plain")
	public String getRescueInfoV1(@Body String body);

}
