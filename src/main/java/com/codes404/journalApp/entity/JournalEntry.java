package com.codes404.journalApp.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.codes404.journalApp.enums.Sentiment;

import lombok.Data;
import lombok.NoArgsConstructor;
// import lombok.Getter;
// import lombok.Setter;
import lombok.NonNull;

import java.time.LocalDateTime;


@Document(collection = "journal_entry")
// @Getter
// @Setter
@Data
@NoArgsConstructor
public class JournalEntry {

    @Id
    private String id;
    @NonNull
    private String title;
    private String content;
    private LocalDateTime date;
    private Sentiment sentiment;

    
}
