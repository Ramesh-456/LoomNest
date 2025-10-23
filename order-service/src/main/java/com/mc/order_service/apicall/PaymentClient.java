package com.mc.order_service.apicall;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(name = "payment-service")
public interface PaymentClient {
	@PostMapping("/payment/get")
	public String msg();
}
