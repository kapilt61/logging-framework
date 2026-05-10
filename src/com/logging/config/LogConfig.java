package logging.config;

import logging.appender.Appender;
import logging.enums.AppenderType;
import logging.enums.LogLevel;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
public class LogConfig {
    private LogLevel defaultLogLevel;
    private AppenderType defaultAppender;
    private Map<String, Config> configs;


    @Data
    public static class Config {
        private LogLevel logLevel;
        private AppenderType appenderType;
    }
}
