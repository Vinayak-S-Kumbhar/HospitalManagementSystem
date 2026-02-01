package com.example.hospitalManagementSystem.error;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatusCode;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class ApiError {
    private LocalDateTime timeStamp;
    private String error;
    private HttpStatusCode statusCode;

    public ApiError(){this.timeStamp = LocalDateTime.now();}

    public ApiError(String error,HttpStatusCode statusCode){
        this();
        this.error = error;
        this.statusCode = statusCode;
    }
}
