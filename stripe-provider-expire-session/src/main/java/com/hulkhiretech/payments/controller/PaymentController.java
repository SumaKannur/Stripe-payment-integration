package com.hulkhiretech.payments.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.constant.Constant;
import com.hulkhiretech.payments.pojo.CreatePaymentRequest;
import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.services.interfaces.PaymentService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping(Constant.PAYMENTS)
@Slf4j
@RequiredArgsConstructor
public class PaymentController {
	
	private final PaymentService paymentService;
	
	@PostMapping
	public PaymentResponse createPayment(
			@RequestBody CreatePaymentRequest createPaymentRequest) {
		log.info("Creating a new payment| "
				+ "createPaymentRequest:{}", createPaymentRequest);
		
		PaymentResponse response = paymentService.createPayment(createPaymentRequest);
		log.info("Payment creation response: {}", response);
		
		return response;
	}
	@GetMapping("/{id}")
	public PaymentResponse getPayment(@PathVariable String id) {
	    log.info("Fetching payment details for id: {}", id);

	    PaymentResponse response = paymentService.getPayment(id);

	    log.info("Get payment response: {}", response);
	    return response;
	}
	@PostMapping("/{id}/expire")
	
	public PaymentResponse expirepayment(@PathVariable String id)
	{
		log.info("Expire payment called id:{}", id);
		
		PaymentResponse response =paymentService.expirePayment(id);
		log.info("Expire payment response:{}", response);
		return response;
	}
	
}
