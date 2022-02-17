package com.kingroad.brainui.pc.health;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheckContoller {

	// 健康状态码
	private static final String OK = "OK";

	@GetMapping("healthCheck")
	public String healthCheck() {
		return OK;
	}

}
