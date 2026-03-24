package com.example.fordicition.diction;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface dictrepo extends MongoRepository<dictmodel, String> {
    
    
}
