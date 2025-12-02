package com.hulkhiretech.payments.services.impl;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.hulkhiretech.payments.constant.ErrorCodeEnum;
import com.hulkhiretech.payments.excepetion.StripeProviderException;
import com.hulkhiretech.payments.http.HttpRequest;
import com.hulkhiretech.payments.http.HttpServiceEngine;
import com.hulkhiretech.payments.pojo.CreatePaymentRequest;
import com.hulkhiretech.payments.pojo.PaymentResponse;
import com.hulkhiretech.payments.services.helper.CreatePaymentHelper;
import com.hulkhiretech.payments.services.helper.ExpirePaymentHelper;
import com.hulkhiretech.payments.services.helper.GetPaymentHelper;
import com.hulkhiretech.payments.services.interfaces.PaymentService;
import com.hulkhiretech.payments.stripe.StripeResponse;
import com.hulkhiretech.payments.util.StripeResponseUtil;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

	private final HttpServiceEngine httpServiceEngine;

	private final CreatePaymentHelper createPaymentHelper;
	private final GetPaymentHelper	getpaymenthelper;
	private final ExpirePaymentHelper expirePaymentHelper;

	private final ChatClient chatClient;

	@Override
	public PaymentResponse createPayment(CreatePaymentRequest createPaymentRequest) {
		log.info("Processing payment creation|| "
				+ "createPaymentRequest: {}", createPaymentRequest);

		// if createPaymementRequest 1st line item quantity is 0 or less then throw exception
		if (createPaymentRequest.getLineItems().get(0).getQuantity() <= 0) {
			throw new StripeProviderException(
					ErrorCodeEnum.INVALID_QUANTITY.getErrorCode(),
					ErrorCodeEnum.INVALID_QUANTITY.getErrorMessage(),
					HttpStatus.BAD_REQUEST
					);
		}

		HttpRequest httpRequest = createPaymentHelper.prepareHttpRequest(
				createPaymentRequest);
		log.info("Prepared HttpRequest: {}", httpRequest);

		ResponseEntity<String> httpResponse = httpServiceEngine.makeHttpCall(httpRequest);
		log.info("HTTP Service response: {}", httpResponse);

		StripeResponse stripeResponse = createPaymentHelper.processResponse(httpResponse);
		log.info("Final PaymentResponse to be returned: {}",stripeResponse );

		PaymentResponse paymentRes = StripeResponseUtil.preparePaymentResponse(stripeResponse);
		

		return paymentRes;
	}

	@Override
	public PaymentResponse getPayment(String id) {
		// TODO Auto-generated method stub
		log.info("Get payment called id;{}", id);
		

		// if createPaymementRequest 1st line item quantity is 0 or less then throw exception
		
		HttpRequest httpRequest = getpaymenthelper.prepareHttpRequest(
				id);
		log.info("Prepared HttpRequest: {}", httpRequest);

		ResponseEntity<String> httpResponse = httpServiceEngine.makeHttpCall(httpRequest);
		log.info("HTTP Service response: {}", httpResponse);

		StripeResponse stripeResponse = getpaymenthelper.processResponse(httpResponse);
	log.info("Final PaymentResponse to be returned: {}", stripeResponse);
	PaymentResponse paymentRes = StripeResponseUtil.preparePaymentResponse(stripeResponse);

	log.info("PaymentResponse constructed: {}", paymentRes);

		return paymentRes;
		
		
		//return "returning from service get payment id: " + id;
	}

	@Override
	public PaymentResponse expirePayment(String id) {
		// TODO Auto-generated method stub
log.info("Expire payment called id;{}", id);
		

		// if createPaymementRequest 1st line item quantity is 0 or less then throw exception
		
		HttpRequest httpRequest = expirePaymentHelper.prepareHttpRequest(
				id);
		log.info("Prepared HttpRequest: {}", httpRequest);

		ResponseEntity<String> httpResponse = httpServiceEngine.makeHttpCall(httpRequest);
		log.info("HTTP Service response: {}", httpResponse);

		StripeResponse stripeResponse = expirePaymentHelper.processResponse(httpResponse);
	log.info("Final PaymentResponse to be returned: {}", stripeResponse);
	PaymentResponse paymentRes = StripeResponseUtil.preparePaymentResponse(stripeResponse);

	log.info("PaymentResponse constructed: {}", paymentRes);

		return paymentRes;
		
		
		
	}

	
	
}
