package com.mail_service.mail_service;

import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.logging.Logger;
import java.util.stream.Stream;

@Getter
@Setter
@Slf4j
@Component
public class MailFileCleanupTask {
    @Value("${file.upload.dir}")
    private String uploadDirPath;
    private Path uploadDir;
    private Logger logger = Logger.getLogger(MailFileCleanupTask.class.getName());

    @PostConstruct
    public void init() {
        uploadDir = Paths.get(uploadDirPath);
    }

    @Scheduled(fixedDelay = 600000) // Runs every 5 minutes
    public void cleanupStaleFiles() {
        // Logic: Define what "old" means (e.g., older than 15 minutes)
        Instant cutOff = Instant.now().minus(15, ChronoUnit.MINUTES);

        try (Stream<Path> files = Files.walk(uploadDir)) {
            files.filter(Files::isRegularFile)
                    .filter(path -> isOlderThan(path, cutOff))
                    .forEach(this::deleteFile);
        } catch (IOException e) {
            logger.info("Could not walk directory:  " + e.getMessage());
        }
    }

    private boolean isOlderThan(Path path, Instant cutOff) {
        try {
            FileTime lastModifiedTime = Files.getLastModifiedTime(path);
            return lastModifiedTime.toInstant().isBefore(cutOff);
        } catch (IOException e) {
            return false; // Skip if we can't read the time
        }
    }

    private void deleteFile(Path path) {
        try {
            Files.deleteIfExists(path);
            logger.info("Cleaned up stale file: " + path.getFileName());
        } catch (IOException e) {
            logger.info("Failed to clean up stale file: " + path.getFileName());
        }
    }

}
