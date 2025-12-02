package com.hulkhiretech.payments.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hulkhiretech.payments.services.interfaces.StripeWebhookService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/v1/stripe/webhook")
@Slf4j
@RequiredArgsConstructor
public class StripeWebhookController {
	
	private final StripeWebhookService stripeWebhookService;
	
	@PostMapping
	public String handleStripeWebhook(
			@RequestHeader("Stripe-Signature") String sigHeader,
			@RequestBody String jsonPayload) {
		log.info("Received Stripe Webhook|| sigHeader:{} | jsonPayload: {}", 
				sigHeader, jsonPayload);
		
		String response = stripeWebhookService.handleStripeWebHook(
				sigHeader, jsonPayload);
		log.info("StripeWebhook processed|| response: {}", response);
		
		return "response";
	}

}
