package com.example.batteryshd.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.batteryshd.model.Batterymodel;
import com.example.batteryshd.model.Batteryshd;

public interface BatterymodelRepo extends MongoRepository<Batterymodel, String>{
    
}
