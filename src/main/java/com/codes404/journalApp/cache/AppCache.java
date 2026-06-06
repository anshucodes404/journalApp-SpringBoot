package com.codes404.journalApp.cache;

import java.util.Map;
import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.codes404.journalApp.entity.ApiEntity;
import com.codes404.journalApp.repository.AppCacheRepository;

import jakarta.annotation.PostConstruct;

@Component
public class AppCache {

    @Autowired
    public AppCacheRepository appCacheRepository;

    public Map<String, String> appCache;

    @PostConstruct
    public void init(){
        appCache = new HashMap<>();

        List<ApiEntity> apis = appCacheRepository.findAll();
        
        for(ApiEntity entity : apis){
            appCache.put(entity.getKey(), entity.getValue());
        }


    }
}
