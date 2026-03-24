package com.example.batteryshd.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Document(collection = "batteryschedule")
@Component
public class Batterymodel {

    private String batteryStatus;
    private String time;        
    private String deviceid;
    private String batterylevel;
    private String location;

    // 這三個方法加進去，HTML 就超簡單
    public int getLevel() {
        if (batterylevel == null || batterylevel.isEmpty()) return 0;
        try {
            return Integer.parseInt(batterylevel.replace("%", "").trim());
        } catch (Exception e) {
            return 0;
        }
    }

    public String getStatusText() {
    if (batteryStatus == null || deviceid == null) return "Unknown";

    String cleaned = batteryStatus.replace(deviceid + " ", "").trim();
    
    
    cleaned = cleaned.replace("v.s5.4.6", "").trim();
    
    return cleaned;
}

    public String getTimeOnly() {
        if (time == null || time.isEmpty()) return "未知時間";
        
        if (time.length() >= 19) {
            return time.substring(0, 19);  
        }
        return time; 
    }
}
