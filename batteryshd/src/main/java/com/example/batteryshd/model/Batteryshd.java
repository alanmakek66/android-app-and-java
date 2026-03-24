package com.example.batteryshd.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Document(collection = "batteryschedule")
@Component
public class Batteryshd {
    @Id
    private ObjectId id;
    private String batteryStatus;
    private String time;        
    private String deviceid;
    private String batterylevel;
    private String location;
    
}
