package logging.formatter;

import logging.model.LogEvent;

public interface Formatter {
    String format(LogEvent event);
}
