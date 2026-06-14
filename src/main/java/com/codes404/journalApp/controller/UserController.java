package com.codes404.journalApp.controller;

import com.codes404.journalApp.api.response.WeatherResponse;
import com.codes404.journalApp.entity.User;
import com.codes404.journalApp.services.UserService;
import com.codes404.journalApp.services.WeatherService;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private WeatherService weatherService;

    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAll();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable String id){
        Optional<User> user = userService.findUserById(new ObjectId(id));
        return user.orElse(null);
    }

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userName = auth.getName();

        User userInDB = userService.findByUserName(userName);
        if(userInDB != null){
            userInDB.setUserName(user.getUserName());
            userInDB.setPassword(passwordEncoder.encode(user.getPassword()));
            userService.saveUser(userInDB);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUser() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userName = auth.getName();

        User userInDB = userService.findByUserName(userName);
        if(userInDB != null){
            userService.deleteByUserName(userName);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @GetMapping("/greeting")
    public ResponseEntity<String> greeting(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userName = auth.getName();
        WeatherResponse res = weatherService.getWeather("Bihar");
        String greet = "";
        if(res != null){
            greet = ", it feels like " + res.getCurrent().getFeelslike() + " " + res.getCurrent().getWeatherDescriptions().get(0);
        }
        return new ResponseEntity<>("Hi " + userName + greet, HttpStatus.OK);
    }
}
