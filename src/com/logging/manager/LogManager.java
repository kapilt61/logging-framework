package logging.manager;

import logging.Logger;
import logging.appender.Appender;
import logging.appender.ConsoleAppender;
import logging.config.ConfigManager;
import logging.config.LogConfig;
import logging.enums.AppenderType;
import logging.formatter.DefaultFormatter;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class LogManager {

    private static final Map<String, Logger> LOGGERS = new HashMap<>();

    private LogManager() {

    }

    public static LogManager getLogManager() {
        return new LogManager();
    }

    public Logger getLogger(Class<?> clazz) {
        String loggerName = clazz.getName();
        return LOGGERS.computeIfAbsent(loggerName, this::getLogger);
    }

    private Logger getLogger(String loggerName) {
        LogConfig.Config logConfig = resolveLoggerName(loggerName);

        Appender appender = getAppender(logConfig.getAppenderType());
        Logger logger = new Logger(loggerName, logConfig.getLogLevel());

        logger.addAppender(appender);
        return logger;
    }


    private Appender getAppender(AppenderType appenderType) {
        return switch (appenderType) {
            case CONSOLE -> new ConsoleAppender(new DefaultFormatter());
            default -> new ConsoleAppender(new DefaultFormatter());
        };
    }

    private LogConfig.Config resolveLoggerName(String loggerName) {
        if (Objects.isNull(loggerName) || loggerName.isEmpty()) {
            return ConfigManager.getDefaultLogConfig();
        }

        LogConfig.Config logConfig = ConfigManager.getLogConfig(loggerName);
        if (Objects.nonNull(logConfig)) {
            return logConfig;
        }

        int lastIndexOfDot = loggerName.lastIndexOf(".");

        loggerName = loggerName.substring(0, lastIndexOfDot);
        return resolveLoggerName(loggerName);
    }

}
