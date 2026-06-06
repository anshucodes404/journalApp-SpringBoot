package com.codes404.journalApp.services;

import com.codes404.journalApp.entity.JournalEntry;
import com.codes404.journalApp.entity.User;
import com.codes404.journalApp.repository.JournalEntryRepository;

import lombok.NonNull;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    @Autowired
    private UserService userService;

    // used to achieve atomicity
    @Transactional
    public void saveEntry(@NonNull JournalEntry journalEntry, String userName){
        User user = userService.findByUserName(userName);
        JournalEntry saved = journalEntryRepository.save(journalEntry);
        user.getJournals().add(saved);
        userService.saveUser(user);
    }

    public List<JournalEntry> getAllJournalsOfUser() {
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(@NonNull ObjectId id) {
        return journalEntryRepository.findById(id);
    }

    @Transactional
    public boolean deleteById(@NonNull String id, String userName) {
        User user = userService.findByUserName(userName);
        boolean deleted = user.getJournals().removeIf(x -> x.getId().equals(id));
        if(deleted){
            userService.saveUser(user);
            journalEntryRepository.deleteById(new ObjectId(id));
        }
        return deleted;
    }

    // public List<JournalEntry> findByUserName(String userName) {

    // }
}
