package com.example.chartproject.demochartproject.model;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;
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
@Document("LanguageCounterShd")
public class AllinoneLanguageCounter {
    private List<cucLanguageCounter> cucLanguageCounters;
}
