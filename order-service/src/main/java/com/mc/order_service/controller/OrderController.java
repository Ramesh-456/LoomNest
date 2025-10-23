package com.mc.order_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mc.order_service.apicall.PaymentClient;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/order")
public class OrderController {
	
	@Autowired
	PaymentClient paymentClient;
	
	@GetMapping("getOrder")
	public String getOrder(HttpServletRequest req) {
		System.out.println(req.getServerPort());
		return paymentClient.msg();
//		return "Order placed";
	}

}
