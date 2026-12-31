package com.example.returndesk.refund;

public class RefundNotAllowedException extends RuntimeException {

    private final String code;

    public RefundNotAllowedException(String code) {
        super(code);
        this.code = code;
    }

    public String code() {
        return code;
    }
}
