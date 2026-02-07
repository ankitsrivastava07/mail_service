package com.mail_service.mail_service.service;

import com.mail_service.mail_service.utility.MailConstant;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class FileProcessingServiceImpl implements FileProcessingService {

    @Value("${file.upload.dir}")
    private String uploadDir;

    @Override
    public List<Map<String, String>> processFile(List<MultipartFile> files) throws IOException {
        List<Map<String, String>> attachments = new ArrayList<>();
        for (MultipartFile file : files) {
            Map<String, String> filePath = new HashMap<>();

            // Create the directory if it doesn't exist
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            File dest = new File(directory, file.getOriginalFilename());
            file.transferTo(dest);
            filePath.put("file_name", dest.getName());
            filePath.put("content-type", file.getContentType());
            filePath.put("file_path", dest.getAbsolutePath());
            attachments.add(filePath);
        }
        return attachments;
    }
}
