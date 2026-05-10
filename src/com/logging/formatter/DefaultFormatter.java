package logging.formatter;

import logging.model.LogEvent;

public class DefaultFormatter implements Formatter {

    @Override
    public String format(LogEvent event) {
        return event.toString();
    }
}
