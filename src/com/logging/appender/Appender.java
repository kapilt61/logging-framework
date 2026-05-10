package logging.appender;

import logging.model.LogEvent;

public interface Appender {
    void append(LogEvent event);
}
