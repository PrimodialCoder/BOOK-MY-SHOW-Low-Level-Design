package com.scaler.bookmyshowlld.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class SignUpResponseDTO {
    private int userId;
    private ResponseStatus status;
    private String message;
}
