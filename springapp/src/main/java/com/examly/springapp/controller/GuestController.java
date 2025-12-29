package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Guest;
import com.examly.springapp.repository.GuestRepo;

@RestController
@RequestMapping("/api/guests")
public class GuestController {
    private final GuestRepo guestRepo;

    public GuestController(GuestRepo guestRepo){
        this.guestRepo = guestRepo;
    }

    @PostMapping
    public ResponseEntity<Guest> addGuest(@RequestBody Guest guest){
        Guest saved = guestRepo.save(guest);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Guest> getAllGuests(){
        return guestRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Guest> getGuestById(@PathVariable Long id){
        return guestRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Guest> updateGuest(@PathVariable Long id, @RequestBody Guest guest){
        return guestRepo.findById(id).map(existing -> {
            existing.setName(guest.getName());
            existing.setPhone(guest.getPhone());
            existing.setEmail(guest.getEmail());
            return ResponseEntity.ok(guestRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<Object> getGuestsByPhone(@PathVariable String phone){
        List<Guest> guests = guestRepo.findByPhone(phone);
        if (guests.isEmpty()) {
            return ResponseEntity.status(204).body("No guest found with phone: " + phone);
        }
        return ResponseEntity.ok(guests);
    }

    @GetMapping("/email/{email}")
    public List<Guest> getGuestsByEmail(@PathVariable String email){
        return guestRepo.findByEmail(email);
    }
}
