package com.mail_service.mail_service.service;

import com.mail_service.mail_service.dto.MailDto;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface MailService {

    void sendEmail(MailDto mailDto, List<Map<String,String>> filePath) throws IOException;
}
