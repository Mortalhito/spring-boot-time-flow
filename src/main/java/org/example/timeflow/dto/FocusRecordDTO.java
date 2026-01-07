package org.example.timeflow.dto;

import lombok.Data;

@Data
public class FocusRecordDTO {
    private String date;
    private String time;
    private Integer focusMinutes;
}