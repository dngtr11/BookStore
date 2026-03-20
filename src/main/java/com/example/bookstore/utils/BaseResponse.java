package com.example.bookstore.utils;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import org.springframework.aot.hint.annotation.Reflective;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties;

import java.io.Serializable;
@JsonInclude(JsonInclude.Include.NON_NULL)

@Data
@JsonPropertyOrder({"code", "success", "title", "message", "data"})
@Reflective
public class BaseResponse<E> implements Serializable {
    private static final long serialVersionUID = -1082791442821228L;
    private String code;
    private String title;
    private String message;
    private E data;

    public BaseResponse() {
        this.code = BaseState.ResponseCode.SUCCESS.getCode();
        this.message = BaseState.getMessage(BaseState.ResponseCode.SUCCESS.getCode());
    }

    public BaseResponse(Integer code) {
        this.code = code.toString();
        this.message = BaseState.getMessage(this.code);
        this.title = BaseState.getTitle(this.code);
    }

    public BaseResponse(String code) {
        this.code = code;
        this.message = BaseState.getMessage(code);
        this.title = BaseState.getTitle(code);
    }

    public BaseResponse(Integer code, String msg) {
        this.code = code.toString();
        this.message = msg;
        this.title = BaseState.getTitle(this.code);

    }

    public BaseResponse(builder<E> builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.message = builder.message;
        this.data = builder.data;
    }

    public String getCode() {
        return this.code;
    }

    public boolean isSuccess() {
        return this.code.equals(BaseState.ResponseCode.SUCCESS.getCode());
    }

    public void setSuccess(boolean success) {

    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String msg) {
        if (this.message != null) {
            this.title = this.message;
        }
        this.message = msg;
    }

    public E getData() {
        return this.data;
    }

    public void setData(E data) {
        this.data = data;
    }

    public String toString() {
        return new JacksonProperties.Json().toString();
    }

    public JacksonProperties.Json toBuffer() {
        return new JacksonProperties.Json();
    }

    public static class builder<E> {
        private String code;
        private String title;
        private String message;
        private E data;

        public builder() {
        }

        public builder<E> code(Integer code) {
            this.code = code.toString();
            this.message = BaseState.getMessage(this.code);
            this.title = BaseState.getTitle(this.code);
            return this;
        }

        public builder<E> code(String code) {
            this.code = code;
            this.message = BaseState.getMessage(this.code);
            return this;
        }

        public builder<E> message(String message) {
            this.message = message;
            return this;
        }

        public builder<E> data(E data) {
            this.data = data;
            return this;
        }

        public builder<E> success(E data) {
            this.code = BaseState.ResponseCode.SUCCESS.getCode();
            this.message = BaseState.getMessage(BaseState.ResponseCode.SUCCESS.getCode());
            this.title = BaseState.getTitle(BaseState.ResponseCode.SUCCESS.getCode());
            this.data = data;
            return this;
        }

        public builder<E> error(String code, E data) {
            this.code = code;
            this.message = BaseState.getMessage(code);
            this.title = BaseState.getTitle(BaseState.ResponseCode.ERROR.getCode());
            this.data = data;
            return this;
        }

        public builder<E> error(String code) {
            this.code = code;
            this.message = BaseState.getMessage(code);
            this.title = BaseState.getTitle(code);
            return this;
        }

        public builder<E> error(String code, String title, String message) {
            this.code = code;
            this.message = MessageContext.getMessage(message);
            this.title = MessageContext.getMessage(title);
            return this;
        }

        public builder<E> error(BusinessException businessException) {
            this.code = businessException.getCode();
            this.message = MessageContext.getMessage(businessException.getMessage());
            this.title = BaseState.getTitle(BaseState.ResponseCode.BUSINESS_EXCEPTION.getCode());
            return this;
        }


        public builder<E> error(Exception ex) {
            this.code = BaseState.ResponseCode.ERROR.getCode();
            this.title = BaseState.getTitle(BaseState.ResponseCode.ERROR.getCode());
            this.message = ex.getMessage();
            return this;
        }

        public builder<E> title(String title) {
            this.title = title;
            return this;
        }

        public BaseResponse<E> build() {
            return new BaseResponse(this);
        }
    }
}
