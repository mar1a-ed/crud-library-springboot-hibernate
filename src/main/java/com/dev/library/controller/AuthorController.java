package com.dev.library.controller;

import com.dev.library.model.Author;
import com.dev.library.model.User;
import com.dev.library.service.AuthorService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/author")
public class AuthorController {

    @Autowired
    private AuthorService service;

    //create
    @PostMapping(value = "/new")
    public ResponseEntity<Author> insert(@RequestBody Author author){
        Author author1 = service.insert(author);
        return ResponseEntity.ok().body(author1);
    }

    //read
    @GetMapping(value = "/{id}")
    public ResponseEntity<Author> findById(@PathVariable Long id){
        Author author = service.findById(id);
        return ResponseEntity.ok().body(author);
    }

    @GetMapping(value = "/search")
    public ResponseEntity<List<Author>> findByNameContainingIgnoreCase(@RequestParam String name){
        List<Author> authors = service.findByNameContainingIgnoreCase(name);
        return ResponseEntity.ok().body(authors);
    }

    @GetMapping(value = "/all")
    public ResponseEntity<List<Author>> findAll(){
        List<Author> authors = service.findAll();
        return ResponseEntity.ok().body(authors);
    }

    //update
    @PutMapping(value = "/{id}")
    public ResponseEntity<Author> update(@PathVariable Long id, @RequestBody Author author){
        Author author1 = service.update(id, author);
        return ResponseEntity.ok().body(author1);
    }

    //delete
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok().build();
    }



}
