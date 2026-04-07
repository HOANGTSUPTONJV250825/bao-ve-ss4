package com.example.tsuptonjv250825_md04_phamvanhoang.dto.response;


import lombok.*;

import java.time.LocalDateTime;
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Builder
public class responseWrapper <T>{
    private int httpCode;
    private boolean success;
    private String message;
    private T data;
    private Object errors;
    private String timeStamp;

    public static <T>responseWrapper<T> success(T data,String message,int httpCode){
        return responseWrapper.<T>builder()
                .httpCode(httpCode)
                .success(true)
                .data(data)
                .message(message)
                .errors(null)
                .timeStamp(LocalDateTime.now().toString())
                .build();
    }

    public static <T> responseWrapper<T> error(T error,String message,int httpCode){
        return responseWrapper.<T>builder()
                .httpCode(httpCode)
                .success(false)
                .message(message)
                .data(null)
                .errors(error)
                .timeStamp(LocalDateTime.now().toString())
                .build();
    }
}
