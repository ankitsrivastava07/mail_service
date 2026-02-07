package com.mail_service.mail_service.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@ToString
@Component
public class MailDto {

    private List<String> to;
    private List<String> cc;
    private List<String> bcc;
    private String subject;
    private String body;
    private List<MultipartFile> attachments;
    private List<Map<String, String>> fileInfo;
}