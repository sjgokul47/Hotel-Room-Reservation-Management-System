package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Payment;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    @GetMapping("/{id}")
    public Payment getPayment(@PathVariable Long id){
        return null;
    }
}
