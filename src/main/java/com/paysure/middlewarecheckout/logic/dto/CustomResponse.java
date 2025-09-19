package com.paysure.middlewarecheckout.logic.dto;

import com.paysure.middlewarecheckout.logic.dto.ninePsb.AccountResponseDto;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.Serializable;

@RestControllerAdvice
public class CustomResponse implements Serializable {
    private int status;
    private Object data;
    private String message;
    private String errorEessage;

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getErrorEessage() {
        return errorEessage;
    }

    public void setErrorEessage(String errorEessage) {
        this.errorEessage = errorEessage;
    }

    @Override
    public String toString() {
        return "CustomResponse{" +
                "status=" + status +
                ", data=" + data +
                ", message='" + message + '\'' +
                '}';
    }
}
