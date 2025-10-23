package com.mc.payment_service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@SpringBootApplication
@EnableDiscoveryClient
@RestController()
@RequestMapping("/payment")
public class PaymentServiceApplication {
	
	private static final Logger logger = LogManager.getLogger(PaymentServiceApplication.class);


	@PostMapping("/get")
	public String msg(HttpServletRequest req) {
		System.out.println(req.getServerPort());
		logger.debug("A debug message");
        logger.info("An info message");
        logger.warn("A warning message");
        logger.error("An error message", new RuntimeException("Example Exception"));
		return "Hello";
	}
	
	
	public static void main(String[] args) {
		SpringApplication.run(PaymentServiceApplication.class, args);
	}

}
