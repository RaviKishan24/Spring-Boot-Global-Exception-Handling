package com.ravi.GlobalException.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class ExceptionResposeDTO {

    private LocalDateTime timeStamp;
    private int statusCode;
    private String error;
    private String message;
    private String path;




}
