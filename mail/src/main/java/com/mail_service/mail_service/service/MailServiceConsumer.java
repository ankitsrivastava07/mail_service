package com.mail_service.mail_service.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.mail_service.mail_service.dto.MailDto;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.javamail.ConfigurableMimeFileTypeMap;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;
import java.util.stream.Stream;

@Getter
@Setter
@Service
public class MailServiceConsumer {

    @Autowired
    private JavaMailSender javaMailSender;
    @Value("${kafka.topic.name}")
    private String topicName;
    @Value("${file.upload.dir}")
    private String uploadDir;
    @Value("${spring.mail.username}")
    private String fromEmail;

    @KafkaListener(topics = "b2c-mail-service", groupId = "user-mail-service-group")
    public void consume(String payload) throws JsonProcessingException {

        ObjectMapper mapper = new ObjectMapper();
        MailDto mailDto = mapper.readValue(payload, MailDto.class);

        try {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(mailDto.getTo().toArray(new String[0]));
            helper.setSubject(mailDto.getSubject());
            helper.setText(mailDto.getBody(), true); // 'true' enables HTML
            if (mailDto.getBcc() != null) helper.setBcc(mailDto.getBcc().toArray(new String[0]));

            if (mailDto.getFileInfo() != null && !mailDto.getFileInfo().isEmpty()) {
                for (Map<String, String> fileInf : mailDto.getFileInfo()) {
                    File file = new File(fileInf.get("file_path"));

                    if (file.exists()) {
                        FileSystemResource resource = new FileSystemResource(file);
                        helper.addAttachment(resource.getFilename(), resource, fileInf.get("content-type"));
                    }
                }

                javaMailSender.send(message);
            }
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        } finally {
            cleanUploadDirectory(uploadDir);
        }
    }

    // 1. Define a static, thread-safe FileTypeMap
    private static final ConfigurableMimeFileTypeMap FILE_TYPE_MAP = new ConfigurableMimeFileTypeMap();

    public String getSafeContentType(File file) {
        // This looks up the internal MIME database bundled with Spring/Java
        // It does NOT rely on the Linux/Windows OS database.
        String contentType = FILE_TYPE_MAP.getContentType(file);

        // Fallback if it returns the default "application/octet-stream"
        // or if you want to be extra safe:
        if (contentType == null || contentType.isEmpty()) {
            return "application/octet-stream";
        }

        return contentType;
    }

    public void cleanUploadDirectory(String directoryPath) {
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