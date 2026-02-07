package com.mail_service.mail_service.service;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public interface FileProcessingService {

    List<Map<String, String>> processFile(List<MultipartFile> files) throws IOException;
}
