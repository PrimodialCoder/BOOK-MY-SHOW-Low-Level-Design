package com.scaler.bookmyshowlld;

import com.scaler.bookmyshowlld.controllers.UserController;
import com.scaler.bookmyshowlld.dtos.SignUpRequestDTO;
import com.scaler.bookmyshowlld.dtos.SignUpResponseDTO;
import com.scaler.bookmyshowlld.models.BaseModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookMyShowLldApplication implements CommandLineRunner {
    @Autowired
    UserController  userController;
    @Override
    public void run(String... args) throws Exception {
        SignUpRequestDTO requestDTO = new SignUpRequestDTO();
        requestDTO.setEmail("tanu@gmail.com");
        requestDTO.setPassword("1234");

        SignUpResponseDTO responseDTO = userController.signup(requestDTO);
        System.out.println(responseDTO.getMessage());
    }

    public static void main(String[] args) {
        SpringApplication.run(BookMyShowLldApplication.class, args);
    }
}
