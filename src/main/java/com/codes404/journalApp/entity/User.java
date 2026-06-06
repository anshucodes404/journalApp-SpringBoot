package com.codes404.journalApp.entity;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
// import lombok.Getter;
// import lombok.Setter;
import lombok.NonNull;


@Document(collection = "users")
// @Getter
// @Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

   @Id
   private String id;

   @Indexed(unique = true)
   @NonNull
   private String userName;
   @NonNull
   private String password;
   private String email;
   private boolean sentimentAnalysis;

   @DBRef
   private List<JournalEntry> journals = new ArrayList<>();
   private List<String> roles;

    
}
