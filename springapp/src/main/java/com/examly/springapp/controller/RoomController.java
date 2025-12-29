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

import com.examly.springapp.model.Room;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;
import com.examly.springapp.repository.RoomRepo;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomRepo roomRepo;
    private final RoomCategoryRepo roomCategoryRepo;

    public RoomController(RoomRepo roomRepo, RoomCategoryRepo roomCategoryRepo){
        this.roomRepo = roomRepo;
        this.roomCategoryRepo = roomCategoryRepo;
    }

    @PostMapping
    public ResponseEntity<Room> addRoom(@RequestBody Room room){
        if (room.getRoomCategory() != null && room.getRoomCategory().getCategoryId() != null) {
            Long catId = room.getRoomCategory().getCategoryId();
            RoomCategory category = roomCategoryRepo.findById(catId).orElse(null);
            room.setRoomCategory(category);           
        }

        Room saved = roomRepo.save(room);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Room> getAllRooms(){
        return roomRepo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Room> getRoomById(@PathVariable Long id){
        return roomRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Room> updateRoom(@PathVariable Long id, @RequestBody Room room){
        return roomRepo.findById(id).map(existing -> {
            existing.setRoomNumber(room.getRoomNumber());
            existing.setPricePerNight(room.getPricePerNight());
            existing.setAvailable(room.isAvailable());
            if (room.getRoomCategory() != null && room.getRoomCategory().getCategoryId() != null) {
                RoomCategory category = roomCategoryRepo.findById(room.getRoomCategory().getCategoryId()).orElse(null);
                existing.setRoomCategory(category);
            }
            return ResponseEntity.ok(roomRepo.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{categoryName}")
    public List<Room> getRoomsByCategoryName(@PathVariable String categoryName){
        return roomRepo.findByRoomCategoryCategoryName(categoryName);
    }

    @GetMapping("/number/{roomNumber}")
    public ResponseEntity<Object> getRoomByNumber(@PathVariable String roomNumber){
        List<Room> rooms = roomRepo.findByRoomNumber(roomNumber);
        if (rooms.isEmpty()) {
            return ResponseEntity.status(404).body("No room found with number: " + roomNumber);
        }
        return ResponseEntity.ok(rooms);
    }
}
