package logging.config;

import com.google.gson.Gson;
import lombok.experimental.UtilityClass;

import java.io.FileReader;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;

@UtilityClass
public class ConfigManager {

    private static LogConfig logConfig;

    public void initConfig(Gson gson) {
        try (FileReader reader = new FileReader("src/com/logging/config/config.json")) {
            logConfig = gson.fromJson(reader, LogConfig.class);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static LogConfig.Config getLogConfig(String loggerName) {
        Map<String, LogConfig.Config> logConfigs = logConfig.getConfigs();
        return logConfigs.get(loggerName);
    }

    public static LogConfig.Config getDefaultLogConfig() {
        Map<String, LogConfig.Config> logConfigs = logConfig.getConfigs();
        return logConfigs.get("root");
    }
}
