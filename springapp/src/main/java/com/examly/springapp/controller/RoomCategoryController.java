package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.exception.RoomCategoryNotFoundException;
import com.examly.springapp.model.RoomCategory;
import com.examly.springapp.repository.RoomCategoryRepo;

@RestController
@RequestMapping("/api/room-categories")
public class RoomCategoryController {

    private final RoomCategoryRepo roomCategoryRepo;

    
    public RoomCategoryController(RoomCategoryRepo roomCategoryRepo) {
        this.roomCategoryRepo = roomCategoryRepo;
    }

    @PostMapping
    public ResponseEntity<RoomCategory> createCategory(@RequestBody RoomCategory roomCategory){
        RoomCategory saved = roomCategoryRepo.save(roomCategory);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/page/{page}/{size}")
    public Page<RoomCategory> getRoomCategoriesPage(@PathVariable int page, @PathVariable int size){
        Pageable pageable = PageRequest.of(page, size);
        return roomCategoryRepo.findAll(pageable);
    }
    

    @GetMapping
    public ResponseEntity<List<RoomCategory>> getAllCategories(){
        List<RoomCategory> categories= roomCategoryRepo.findAll();
        if(categories.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
    public ResponseEntity <RoomCategory> getCategoryById(@PathVariable Long id){
        RoomCategory category = roomCategoryRepo.findById(id).orElseThrow(() -> new RoomCategoryNotFoundException("Room category not found"));
        return ResponseEntity.ok(category);
    }

    @PutMapping({"/{id}"})
    public RoomCategory updateCategory(@PathVariable Long id, @RequestBody RoomCategory roomCategory){
        roomCategory.setCategoryId(id);
        return roomCategoryRepo.save(roomCategory);
    }

    @DeleteMapping({"/{id}"})
    public void deleteCategory(@PathVariable Long id){
        roomCategoryRepo.deleteById(id);
    }
}