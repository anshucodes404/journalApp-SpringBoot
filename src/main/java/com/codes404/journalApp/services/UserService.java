package com.codes404.journalApp.services;

import com.codes404.journalApp.entity.User;
import com.codes404.journalApp.repository.UserRepository;

import lombok.NonNull;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private static final PasswordEncoder passEnc = new BCryptPasswordEncoder();

    public void saveNewUser(@NonNull User user) {
        user.setPassword(passEnc.encode(user.getPassword()));
        user.setRoles(Arrays.asList("USER"));
        userRepository.save(user);
    }

    public void saveUser(@NonNull User user) {
        userRepository.save(user);
    }
   
    public List<User> getAll() {
        return userRepository.findAll();
    }

    public Optional<User> findUserById(@NonNull ObjectId id) {
        return userRepository.findById(id);
    }

    public void deleteById(@NonNull ObjectId id) {
        userRepository.deleteById(id);
    }

    public User findByUserName(String userName){
       return userRepository.findByUserName(userName);
    }

    public void deleteByUserName(String userName){
        userRepository.deleteByUserName(userName);
    }
}
