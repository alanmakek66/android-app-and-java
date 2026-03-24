package com.example.fordicition.diction.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import com.example.fordicition.diction.dictmodel;
import com.example.fordicition.diction.dictpax;
import com.example.fordicition.diction.dictrepo;
import com.mongodb.client.result.UpdateResult;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;  // 可選，上面有寫的話可以用

@Service
@RequiredArgsConstructor
public class dictService {
    private final MongoTemplate mongoTemplate;

    // 固定這一筆 dict document 的 _id（強烈建議用字串）
    private static final String DICT_ID = "global_dict";

    

    // 加入 source（不允許重複 ← 最常用）
    public void addToSource(String word) {
        mongoTemplate.updateFirst(
            Query.query(Criteria.where("_id").is(DICT_ID)),
            new Update().addToSet("source", word),
            dictmodel.class
        );
    }

    public boolean removeLastFromTranslatelist() {
    UpdateResult result = mongoTemplate.updateFirst(
        Query.query(Criteria.where("_id").is(DICT_ID)),
        new Update().pop("translatelist", Update.Position.LAST),  // LAST = 移除最後一個
        dictmodel.class
    );

    // 如果有實際修改到文件（matchedCount > 0 且 modifiedCount > 0），代表成功移除
    return result.getMatchedCount() > 0 && result.getModifiedCount() > 0;
}

    
    public void addToSourceAllowDuplicate(String word) {
        mongoTemplate.updateFirst(
            Query.query(Criteria.where("_id").is(DICT_ID)),
            new Update().push("translatelist", word),
            dictmodel.class
        );
    }

    

    // 加入 target（不允許重複）
    public void addToTarget(String word) {
        mongoTemplate.updateFirst(
            Query.query(Criteria.where("_id").is(DICT_ID)),
            new Update().addToSet("target", word),
            dictmodel.class
        );
    }

    // 加入 target（允許重複）
    public void addToTargetAllowDuplicate(String word) {
        mongoTemplate.updateFirst(
            Query.query(Criteria.where("_id").is(DICT_ID)),
            new Update().push("target", word),
            dictmodel.class
        );
    }
    
}
