package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    
    @GetMapping
    public ResponseEntity<Object> getAllPayments() {
        return ResponseEntity.ok().build();
    }
}