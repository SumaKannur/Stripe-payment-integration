package com.hulkhiretech.payments.constant;

import lombok.Getter;

@Getter
public enum ErrorCodeEnum {
	INVALID_QUANTITY("40001", "Inavlid quantity provide 1 or above"),
	GENERIC_ERROR("40000", "unable to process this request please try again later."),
	UNABLE_TO_CONNECT_TO_STRIPE("40002","unable to connect to stripe"),
   PAYMENT_CREATION_FAILED("40003", "PAYMENT CREATION FAILED"),
	STRIPE_ERROR("40004","<dynamically prepare from stripe error messsage >"),
	GET_PAYMENT_CREATION_FAILED("40005", "GET PAYMENT FAILED"),
	INVAILD_STRIPE_SIGNATURE("40006", "Invalid stripe signature");

    private final String errorCode;
    private final String errorMessage;

    ErrorCodeEnum(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

}
