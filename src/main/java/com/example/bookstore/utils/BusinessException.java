package com.example.bookstore.utils;

public class BusinessException extends RuntimeException{
    private String code;
    private String message;
    private String title;
    private Object[] args;

    public BusinessException() {
    }

    public BusinessException(BusinessState businessState, Object... orgs) {
        this(businessState.getCode(),businessState.getTitle(), businessState.getMsg(), orgs);
    }

    public BusinessException(String message) {
        super(message);
        this.message = message;
        this.title = BaseState.ResponseCode.BUSINESS_EXCEPTION.getTitle();
        this.code = BaseState.ResponseCode.BUSINESS_EXCEPTION.getCode();
    }

    /*public BusinessException(String message, Object... args) {
        super(message);
        this.message = message;
        this.args = args;
        this.code = BaseState.ResponseCode.BUSINESS_EXCEPTION.getCode();
    }*/

    public BusinessException(String code, String message, Object... args) {
        super(message);
        this.message = message;
        this.title = BaseState.ResponseCode.BUSINESS_EXCEPTION.getTitle();
        this.args = args;
        this.code = code;
    }

    public BusinessException(String code, String title, String message, Object... args) {
        super(message);
        this.message = message;
        this.title = title;
        this.args = args;
        this.code = code;
    }

    public BusinessException(Integer code, String message, Throwable throwable) {
        super(message, throwable);
        this.message = message;
        this.title = BaseState.ResponseCode.BUSINESS_EXCEPTION.getTitle();
        this.code = code.toString();
    }

    public BusinessException(String code, String message) {
        super(message);
        this.message = message;
        this.title = BaseState.ResponseCode.BUSINESS_EXCEPTION.getTitle();
        this.code = code;
    }

    public BusinessException(String code, String message, Throwable throwable) {
        super(throwable);
        this.message = message;
        this.title = BaseState.ResponseCode.UN_CAPTURE_EXCEPTION.getTitle();
        this.code = code;
    }

    public BusinessException(Integer code, Throwable throwable) {
        super(throwable);
        this.title = BaseState.ResponseCode.UN_CAPTURE_EXCEPTION.getTitle();
        this.code = code.toString();
        this.message = throwable.getLocalizedMessage();
    }

    public BusinessException(String code, Throwable throwable) {
        super(throwable);
        this.title = BaseState.ResponseCode.UN_CAPTURE_EXCEPTION.getTitle();
        this.code = code;
        this.message = throwable.getLocalizedMessage();
    }

    public BusinessException(Throwable throwable) {
        super(throwable);
        this.title = BaseState.ResponseCode.UN_CAPTURE_EXCEPTION.getTitle();
        this.code = BaseState.ResponseCode.UN_CAPTURE_EXCEPTION.getCode();
        this.message = throwable.getLocalizedMessage();
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public Object[] getArgs() {
        return args;
    }

    public String getTitle() {
        return title;
    }
}
