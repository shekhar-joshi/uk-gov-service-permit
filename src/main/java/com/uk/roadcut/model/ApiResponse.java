package com.uk.roadcut.model;

public class ApiResponse<T> {
    private String status;
    private String message;
    private T data;
    private Object response;

    public ApiResponse(String status, String message, T data, Object response) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.response = response;
    }

}