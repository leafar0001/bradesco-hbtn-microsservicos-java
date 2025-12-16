package com.example.demo.exception;

public class UserErrorResponse {
    private int status;
    private String message;

    public UserErrorResponse(int status, String message) {
        this.status = status;
        this.message = message;
    }

  public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public int getStatus() {
        return status;
    }

  

    public void setMessage(String message) {
        this.message = message;
    }
}
