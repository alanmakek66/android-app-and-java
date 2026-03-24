package com.example.chartproject.demochartproject.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.chartproject.demochartproject.model.AllinoneLanguageCounter;
import com.example.chartproject.demochartproject.model.Allstation;

public interface AllstationRepo extends MongoRepository<Allstation,String> {
    
}
