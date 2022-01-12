package com.kingroad.brainui.pc.video.dto;

import com.kingroad.brainui.web.crosscache.dto.LngLatDto;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(description = "经纬度信息")
public class VideoListByLngLat {

	@ApiModelProperty("经纬度串'lng,lat,lng,lat,...'")
	private String[] params;
}
