package com.example.chartproject.demochartproject.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.chartproject.demochartproject.model.cucCounter;

public interface usageRepo extends MongoRepository<cucCounter,String> {
    
}
