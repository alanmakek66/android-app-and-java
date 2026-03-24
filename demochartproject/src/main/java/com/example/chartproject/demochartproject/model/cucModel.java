package com.example.chartproject.demochartproject.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

@Component
public class cucModel {
    private List<String> stafflog;
    private List<String> paxlog;
    private LocalDateTime time;

    
}
