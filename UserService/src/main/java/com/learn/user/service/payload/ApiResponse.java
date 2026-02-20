package com.learn.user.service.payload;

import lombok.*;
import org.springframework.http.HttpStatus;



public class ApiResponse {

    private String message;
    private boolean success;
    private HttpStatus status;

    // default constructor
    public ApiResponse() {
    }

    // constructor
    public ApiResponse(String message, boolean success, HttpStatus status) {
        this.message = message;
        this.success = success;
        this.status = status;
    }

    // getters & setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }
}


