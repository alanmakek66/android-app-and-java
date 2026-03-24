package com.example.batteryui.batteryui.model;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Component
public class batteryshd {
    private String batteryStatus;
    private String time;
    private String deviceid;
    private String batterylevel;
    private String location;
    private String level;
    private String statusText;
    private String timeOnly;


    
}
