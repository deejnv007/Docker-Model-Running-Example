package com.example.dockerModel.tool;

import org.slf4j.Logger;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.context.i18n.LocaleContextHolder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class SimpleDateTimeTool {
    private final Logger logger = org.slf4j.LoggerFactory.getLogger(SimpleDateTimeTool.class);

    @Tool(description = "A tool to get the current timestamp in the user's local timezone")
    public String getCurrentTimestamp(@ToolParam(required = false) String unused) {
        this.logger.info("Called getCurrentTimestamp tool");
       return LocalDateTime.now()
               .atZone(LocaleContextHolder.getTimeZone().toZoneId())
               .toString();
    }

    void setAlarm(@ToolParam(description = "Time in ISO-8601 Format") String time) {
        var dateTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        this.logger.info("Set the Alarm. {}", dateTime);
    }
}
