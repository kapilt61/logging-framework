package logging;

import logging.appender.Appender;
import logging.enums.LogLevel;
import logging.model.LogEvent;

import java.util.ArrayList;
import java.util.List;

public class Logger {

    private final String loggerName;
    private final LogLevel logLevel;
    private final List<Appender> appenders = new ArrayList<>();

    public Logger(String loggerName, LogLevel logLevel) {
        this.loggerName = loggerName;
        this.logLevel = logLevel;
    }

    public void addAppender(Appender appender) {
        appenders.add(appender);
    }

    private void log(LogLevel level, String message) {
        if (logLevel.getPriority() <= level.getPriority()) {
            for (Appender appender : appenders) {
                LogEvent event = new LogEvent(loggerName, level, message);
                appender.append(event);
            }
        }
    }

    public void debug(String message) {
        log(LogLevel.DEBUG, message);
    }

    public void info(String message) {
        log(LogLevel.INFO, message);
    }

    public void error(String message) {
        log(LogLevel.ERROR, message);
    }

}
