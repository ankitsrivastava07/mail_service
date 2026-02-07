package com.mail_service.mail_service.controller;

import com.mail_service.mail_service.dto.ApiResponse;
import com.mail_service.mail_service.dto.MailDto;
import com.mail_service.mail_service.service.FileProcessingService;
import com.mail_service.mail_service.service.MailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

@Slf4j
@RestController
@RequestMapping("/api/v1/mail")
public class MailController {

    @Autowired
    private MailService mailService;
    @Autowired
    private FileProcessingService fileProcessingService;

    @PostMapping(value = "/send", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> sendMail(@ModelAttribute MailDto mailDto, @RequestHeader("userId") String userId,
                                      @RequestHeader("subscriptionCode") String subscriptionCodd) throws IOException {

        List<Map<String, String>> filePath = fileProcessingService.processFile(mailDto.getAttachments());
        CompletableFuture.runAsync(() -> {
            try {
                mailService.sendEmail(mailDto, filePath);
            } catch (Exception e) {
                e.printStackTrace();
                // Logic: Log if Kafka is down, but don't crash the user's response
                // log.error("Kafka Send Failed: {}", e.getMessage());
            }
        }).orTimeout(1000, TimeUnit.SECONDS).exceptionally(ex -> {

            log.info("Exception has been occurred " + ex.getMessage(), ex);
            return null;
        });
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMsg("Mail sent successfully");
        apiResponse.setSuccess(Boolean.TRUE);

        return new ResponseEntity<>(apiResponse, HttpStatus.OK);
    }

}
