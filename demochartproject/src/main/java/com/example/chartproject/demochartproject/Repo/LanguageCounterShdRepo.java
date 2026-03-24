package com.example.chartproject.demochartproject.Repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.chartproject.demochartproject.model.cucLanguageCounter;

public interface LanguageCounterShdRepo extends MongoRepository<cucLanguageCounter,String>  {
    
}
