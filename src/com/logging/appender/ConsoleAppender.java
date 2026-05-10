package logging.appender;

import logging.formatter.Formatter;
import logging.model.LogEvent;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ConsoleAppender implements Appender {

    private final Formatter formatter;

    @Override
    public void append(LogEvent event) {
        System.out.println(formatter.format(event));
    }
}