package com.codes404.journalApp.repository;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.codes404.journalApp.entity.ApiEntity;

public interface AppCacheRepository extends MongoRepository<ApiEntity, ObjectId> {

}
