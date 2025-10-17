package com.practice.saga.payment.service.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Controller;

@Controller
public class PaymentController {
	
	Logger LOGGER = LoggerFactory.getLogger(PaymentController.class);
	
	@KafkaListener(
			topics="new-order",
			groupId = "orders-group"
	)
	public void processPayment(String event) {
		LOGGER.info("Payment process event "+ event);
	}
}
