package com.example.fordicition.diction.service;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.example.fordicition.diction.dictmodel;
import com.example.fordicition.diction.dictpax;
import com.mongodb.client.result.UpdateResult;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class paxdictService {
    private final MongoTemplate mongoTemplate;

    // 固定這一筆 dict document 的 _id（強烈建議用字串）
    private static final String DICT_ID = "global_dict";
    

    public void addToSourceAllowDuplicate(String word) {
        mongoTemplate.updateFirst(
            Query.query(Criteria.where("_id").is(DICT_ID)),
            new Update().push("translatelist", word),
            dictpax.class
        );
    }

    public boolean removeLastFromTranslatelist() {
    UpdateResult result = mongoTemplate.updateFirst(
        Query.query(Criteria.where("_id").is(DICT_ID)),
        new Update().pop("translatelist", Update.Position.LAST),  // LAST = 移除最後一個
        dictpax.class
    );

    // 如果有實際修改到文件（matchedCount > 0 且 modifiedCount > 0），代表成功移除
    return result.getMatchedCount() > 0 && result.getModifiedCount() > 0;
}
    
}
