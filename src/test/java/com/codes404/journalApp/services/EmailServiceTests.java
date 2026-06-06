package com.codes404.journalApp.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {

    @Autowired
    private EmailService emailService;

    @Test
    public void send(){
        String body = "Hi, aap kaise hain ? \n Spring Boot se mail bheja hai ye !!, Maine Spring Boot me mail bhejna seekh liya ab cron job set krna seekhunga kal";
        emailService.sendEmail("24051085@kiit.ac.in", "Regarding Spring Boot", body);
    }
}
