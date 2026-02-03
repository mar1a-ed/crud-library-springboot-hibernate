package com.dev.library.controller;

import com.dev.library.model.User;
import com.dev.library.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/user")
public class UserController {

    @Autowired
    private UserService service;

    //create
    @PostMapping(value = "/new")
    public ResponseEntity<User> insert(@RequestBody User user){
        User user1 = service.insert(user);
        return ResponseEntity.ok().body(user1);
    }

    //read
    @GetMapping(value = "/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id){
        User user = service.findById(id);
        return ResponseEntity.ok().body(user);
    }

    @GetMapping(value = "/search")
    public ResponseEntity<List<User>> findByNameContainingCase(@RequestParam String name){
        List<User> users = service.findByNameContainingCase(name);
        return ResponseEntity.ok().body(users);
    }

    @GetMapping(value = "/all")
    public ResponseEntity<List<User>> findAll(){
        List<User> users = service.findAll();
        return ResponseEntity.ok().body(users);
    }

    //update
    @PutMapping(value = "/{id}")
    public ResponseEntity<User> update(@PathVariable Long id, @RequestBody User user){
        User user1 = service.update(id, user);
        return ResponseEntity.ok().body(user1);
    }

    //delete
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok().build();
    }
}
