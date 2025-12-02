package com.hulkhiretech.payments.services.interfaces;

public interface StripeWebhookService {
  

 public String handleStripeWebHook(String sigheader, String jsonpayload);
  
	  
  
}
