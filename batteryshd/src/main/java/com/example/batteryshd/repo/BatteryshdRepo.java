package com.example.batteryshd.repo;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.batteryshd.model.Batteryshd;

public interface BatteryshdRepo extends MongoRepository<Batteryshd, ObjectId> {
    
}
