package com.DanielObe.thesisBackend.dto;

import java.time.LocalDateTime;

public class CalendarItem {

    private String type;
    private LocalDateTime dateTime;
    private String title;
    private String details;

    public CalendarItem(String type, LocalDateTime dateTime, String title, String details) {
        this.type = type;
        this.dateTime = dateTime;
        this.title = title;
        this.details = details;
    }

    public String getType() {
        return type;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getTitle() {
        return title;
    }

    public String getDetails() {
        return details;
    }
}