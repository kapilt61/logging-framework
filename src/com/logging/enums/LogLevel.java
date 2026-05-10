package logging.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum LogLevel {
    DEBUG(1),
    INFO(2),
    ERROR(3);

    private final int priority;
}




