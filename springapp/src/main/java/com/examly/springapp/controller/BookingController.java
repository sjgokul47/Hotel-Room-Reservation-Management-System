package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Booking;

@RestController
@RequestMapping("/api/booking")
public class BookingController {
    @GetMapping("/{id}")
    public Booking getBooking(@PathVariable Long id){
        return null;
    }
}
