package logging.model;

import logging.enums.LogLevel;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class LogEvent {
    private String logger;
    private LogLevel logLevel;
    private String threadName;
    private LocalDateTime timestamp;
    private String message;

    public LogEvent(String logger, LogLevel logLevel, String message) {
        this.logger = logger;
        this.logLevel = logLevel;
        this.threadName = Thread.currentThread().getName();
        this.timestamp = LocalDateTime.now();
        this.message = message;
    }
}
