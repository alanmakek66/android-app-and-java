package com.example.chartproject.demochartproject.model;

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
@Component
@Document("LanguageCounterShd")
public class cucLanguageCounter {
    private String cucid;
    private LanguageList languageList;
    
    
}
