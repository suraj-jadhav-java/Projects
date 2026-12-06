package com.suraj.studentmanagementsystem.entity;

import java.time.LocalDateTime;

public class ErrorResponse {
    private String message;
    private Integer status;
    private LocalDateTime timeStamp;

    public ErrorResponse() {}

    public ErrorResponse(String message, Integer status, LocalDateTime dateTime) {
        this.message = message;
        this.status = status;
        this.timeStamp = dateTime;
    }

    public Integer getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }
}
