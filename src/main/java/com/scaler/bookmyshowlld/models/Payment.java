package com.scaler.bookmyshowlld.models;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Entity
public class Payment extends BaseModel{
    private double amount;
    private String refNumber;
    private Date paymentDate;
    @Enumerated(EnumType.STRING)
    private PaymentMode paymentMode;
    @Enumerated(value = EnumType.STRING)
    private PaymentStatus paymentStatus;
    @Enumerated(EnumType.STRING)
    private PaymentGateway paymentGateway;
//    1 booking can have multiple payments but one payment is for one booking
    @ManyToOne
    private Booking booking;


}
