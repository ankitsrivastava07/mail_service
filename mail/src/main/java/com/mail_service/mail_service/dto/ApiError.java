package com.mail_service.mail_service.dto;

import com.mail_service.mail_service.converter.ObjectMapper;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApiError {
    private String message;
    private Boolean success;
    private Object errorDetails;
}
