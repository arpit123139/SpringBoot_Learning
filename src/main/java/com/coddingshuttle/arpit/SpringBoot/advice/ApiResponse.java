package com.coddingshuttle.arpit.SpringBoot.advice;

import com.coddingshuttle.arpit.SpringBoot.ApiError.ApiError;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApiResponse<T> {

    //    @JsonFormat(pattern = "hh:mm:ss dd-MM-yyyy")
    private LocalDateTime timeStamp;
    private T data;
    private ApiError error;

    public ApiResponse() {
        this.timeStamp = LocalDateTime.now();
    }

    public ApiResponse(T data) {
        this();
        this.data = data;
    }

    public ApiResponse(ApiError error) {
        this();
        this.error = error;
    }
}
