package com.codes404.journalApp.scheduler;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.codes404.journalApp.entity.JournalEntry;
import com.codes404.journalApp.entity.User;
import com.codes404.journalApp.enums.Sentiment;
import com.codes404.journalApp.repository.UserRepositoryImpl;
import com.codes404.journalApp.services.EmailService;

@Component
public class UserScheduler {

    @Autowired
    private EmailService emailService;

    @Autowired
    private UserRepositoryImpl userRepositoryImpl;



    @Scheduled(cron = "0 0 9 * * SUN")
    public void fetchUsersAndSendSAMail() {
        List<User> users = userRepositoryImpl.getUserForSA();

        for (User user : users) {
            List<JournalEntry> journals = user.getJournals();

            List<Sentiment> sentiments = journals.stream()
                    .filter(x -> x.getDate().isAfter(LocalDateTime.now().minus(7, ChronoUnit.DAYS)))
                    .map(x -> x.getSentiment()).collect(Collectors.toList());

            Map<Sentiment, Integer> sentimentCount = new HashMap<>();

            for(Sentiment sentiment : sentiments) {
                if(sentiment != null){
                    sentimentCount.put(sentiment, sentimentCount.getOrDefault(sentiment, 0) + 1);
                }
            }

            Sentiment mostFreqSentiment = null;

            int maxCount = 0;
            for(Map.Entry<Sentiment, Integer> entries : sentimentCount.entrySet()){
                if(entries.getValue() > maxCount) {
                    maxCount = entries.getValue();
                    mostFreqSentiment = entries.getKey();
                }
            }

            if(mostFreqSentiment != null){
                emailService.sendEmail(user.getEmail(), "Sentiment for last 7 days", mostFreqSentiment.toString());
            }

        }
    }

}
