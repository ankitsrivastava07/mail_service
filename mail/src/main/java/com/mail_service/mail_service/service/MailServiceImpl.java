package com.mail_service.mail_service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mail_service.mail_service.dto.ApiResponse;
import com.mail_service.mail_service.dto.MailDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

@Service
public class MailServiceImpl implements MailService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;
    @Value("${kafka.topic.name}")
    private String topicName;
    private Logger logger = LoggerFactory.getLogger(MailServiceImpl.class);

    @Override
    public void sendEmail(MailDto mailDto, List<Map<String, String>> filePath) throws IOException {
        long timeInMillis = System.currentTimeMillis();
        logger.info("Request Mail: at {} and payload: {}", timeInMillis, mailDto);

        mailDto.setAttachments(null);
        mailDto.setFileInfo(filePath);
        ObjectMapper objectMapper = new ObjectMapper();
        String payload = objectMapper.writeValueAsString(mailDto);

        logger.info("Mail Request Payload: {} ", payload);
        kafkaTemplate.send(topicName, payload);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMsg("Mail sent successfully");
        apiResponse.setSuccess(Boolean.TRUE);
        // return apiResponse;
    }

    public void clearFilesOnly(String directoryPath) {
        Path path = Paths.get(directoryPath);

        if (!Files.exists(path)) return;
        try (Stream<Path> stream = Files.walk(path)) {
            stream.filter(Files::isRegularFile) // Logic: ONLY pick files, skip directories
                    .forEach(file -> {
                        try {
                            Files.deleteIfExists(file);
                            System.out.println("Deleted file: " + file.getFileName());
                        } catch (IOException e) {
                            // Logic: Handles "Access Denied" or "File in Use"
                            System.err.println("Could not delete " + file + " : " + e.getMessage());
                        }
                    });
        } catch (IOException e) {
            System.err.println("Error accessing directory: " + e.getMessage());
        }
    }

}

