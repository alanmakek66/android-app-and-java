package com.example.fordicition.diction;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface dictpaxrepo extends MongoRepository<dictpax, String> {
    
}
