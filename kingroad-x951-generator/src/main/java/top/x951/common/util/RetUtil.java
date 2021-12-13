package top.x951.common.util;

import com.kuiren.common.easyui.RetData;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

public class RetUtil {

	public static RetData<?> ok() {
		RetData<Object> retData = new RetData<>();
		retData.setSuccess(true);
		retData.setRtnCode(200);
		ResultData resultData = getResultData();
		if (resultData != null) {
			retData.setData(resultData.getData());
			retData.setMsg(resultData.getMsg());
		} else {
			retData.setMsg("操作成功!");
		}
		return retData;
	}

	public static <T> RetData<T> ok(T data) {
		RetData<T> retData = new RetData<>();
		retData.setSuccess(true);
		retData.setRtnCode(200);
		retData.setData(data);
		retData.setMsg("操作成功!");
		return retData;
	}

	public static <T> RetData<T> ok(T data, String msg) {
		RetData<T> retData = new RetData<>();
		retData.setSuccess(true);
		retData.setRtnCode(200);
		retData.setData(data);
		retData.setMsg(msg);
		return retData;
	}

	public static <T> RetData<T> error(String msg) {
		RetData<T> retData = new RetData<>();
		retData.setSuccess(false);
		retData.setRtnCode(500);
		retData.setMsg(msg);
		return retData;
	}

	// 设置默认返回结果
	public static void setResultData(ResultData resultData) {
		SpringUtil.getRequest().setAttribute("RESULT_DATA", resultData);
	}

	// 获取默认返回结果
	public static ResultData getResultData() {
		return (ResultData) SpringUtil.getRequest().getAttribute("RESULT_DATA");
	}

	@Data
	@ApiModel("结果数据")
	@AllArgsConstructor
	public static class ResultData {

		@ApiModelProperty("结果数据")
		private Object data;
		
		@ApiModelProperty("结果信息")
		private String msg;
		
	}

}
