package com.example.chartproject.demochartproject.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.chartproject.demochartproject.model.AllinoneLanguageCounter;
import com.example.chartproject.demochartproject.model.cucCounter;

public interface LanguageAllCounter extends MongoRepository<AllinoneLanguageCounter,String> {
    
}
