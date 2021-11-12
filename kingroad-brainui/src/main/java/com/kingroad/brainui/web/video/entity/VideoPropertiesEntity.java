package com.kingroad.brainui.web.video.entity;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import io.swagger.annotations.ApiModel;
import lombok.Data;

@Data
@ApiModel(description = "视频属性信息")
@Component
@ConfigurationProperties(prefix = "toll.video")
public class VideoPropertiesEntity {

	private String videoSurveillance;
	private String defaultLeftId;
	private String defaultRightId;
	private String videoUser;
	private String videoPassword;
	private String videoLoginUrl;
	private String host;
	private String appKey;
	private String secret;
	private String scheme;
}
