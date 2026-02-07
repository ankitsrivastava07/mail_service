package com.mail_service.mail_service.exception_handler;

import com.mail_service.mail_service.dto.ApiError;
import org.apache.tomcat.util.http.fileupload.impl.FileCountLimitExceededException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.multipart.MultipartException;

@ControllerAdvice
public class ExceptionHandler {

     @org.springframework.web.bind.annotation.ExceptionHandler(FileCountLimitExceededException .class)
    public ResponseEntity<?> handleException(FileCountLimitExceededException ex) {

        ApiError apiError = new ApiError();
        apiError.setMessage("Too many files uploaded.Maximum allowed is " + ex.getLimit());
        apiError.setSuccess(Boolean.FALSE);

        return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
    }

}
