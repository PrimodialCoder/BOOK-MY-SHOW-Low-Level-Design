package com.scaler.bookmyshowlld.service;


import com.scaler.bookmyshowlld.models.User;
import com.scaler.bookmyshowlld.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class UserService {
    UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User signUp(String email, String password){
        Optional<User> userOptional = userRepository.findByEmail(email);
        if(userOptional.isPresent()){
            throw new RuntimeException("User already exists");
        }

        User user = new User();
        user.setEmail(email);
        user.setPassword(password);
        user.setUserName(email);
        user.setFirstName("Temp user");
        user.setLastName("");
        user.setBookings(new ArrayList<>());
        return userRepository.save(user);

    }
}
