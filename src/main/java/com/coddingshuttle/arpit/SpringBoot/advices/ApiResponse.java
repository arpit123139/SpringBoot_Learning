package com.coddingshuttle.arpit.SpringBoot.advices;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApiResponse <T>{

    private T data;
    private ApiError error;
    private LocalDateTime timestamp;

    public ApiResponse(){
        this.timestamp=LocalDateTime.now();
    }

    public ApiResponse(T data) {
        this.data=data;
    }
    public ApiResponse(ApiError apiError){
        this.error=apiError;
    }

}
