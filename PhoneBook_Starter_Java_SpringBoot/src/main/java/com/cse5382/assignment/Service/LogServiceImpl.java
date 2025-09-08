package com.cse5382.assignment.Service;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class LogServiceImpl implements LogService{
    private static final String LOG_FILE = "logs/audit.log";
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void logAction(String action, String name) {
        String timestamp = LocalDateTime.now().format(FORMATTER);
        String entry = String.format("[%s] ACTION: %s%s%n", timestamp, action, name != null ? " - " + name : "");

        // Directly use the root
        File logFile = new File("/", "audit.log");

        try (FileWriter writer = new FileWriter(logFile, true)) {
            writer.write(entry);
            System.out.println("Logged to: " + logFile.getAbsolutePath());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
