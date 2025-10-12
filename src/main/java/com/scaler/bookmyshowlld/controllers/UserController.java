package com.scaler.bookmyshowlld.controllers;

import com.scaler.bookmyshowlld.dtos.ResponseStatus;
import com.scaler.bookmyshowlld.dtos.SignUpRequestDTO;
import com.scaler.bookmyshowlld.dtos.SignUpResponseDTO;
import com.scaler.bookmyshowlld.models.User;
import com.scaler.bookmyshowlld.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {

    private UserService userService;

    UserController(UserService userService) {
        this.userService = userService;
    }

    public SignUpResponseDTO signup(SignUpRequestDTO requestDTO){
        SignUpResponseDTO responseDTO = new SignUpResponseDTO();
        try{
            User user = userService.signUp(requestDTO.getEmail(),  requestDTO.getPassword());
            responseDTO.setStatus(ResponseStatus.SUCCESS);
            responseDTO.setMessage("user created successfully");
            responseDTO.setUserId(user.getId());
        }catch(Exception e){
            responseDTO.setStatus(ResponseStatus.FAILED);
            responseDTO.setMessage(e.getMessage());
        }
        return responseDTO;
    }
}
