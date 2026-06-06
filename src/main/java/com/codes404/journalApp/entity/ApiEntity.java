package com.codes404.journalApp.entity;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;


@Document(collection = "api_entity")
@Data
public class ApiEntity {
    private String key;
    private String value;
}
