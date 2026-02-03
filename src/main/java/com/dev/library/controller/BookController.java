package com.dev.library.controller;

import com.dev.library.model.Author;
import com.dev.library.model.Book;
import com.dev.library.service.BookService;
import jakarta.annotation.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/book")
public class BookController {

    @Autowired
    private BookService service;

    //create
    @PostMapping(value = "/new")
    public ResponseEntity<Book> insert(@RequestBody Book book){
        Book book1 = service.insert(book);
        return ResponseEntity.ok().body(book1);
    }

    //read
    @GetMapping(value = "/{id}")
    @Nullable
    public ResponseEntity<Book> findById(@PathVariable Long id){
        Book book = service.findById(id);
        return ResponseEntity.ok().body(book);
    }

    @GetMapping(value = "/search")
    public ResponseEntity<List<Book>> findByNameContainingIgnoreCase(@RequestParam String name){
        List<Book> books = service.findByNameContainingIgnoreCase(name);
        return ResponseEntity.ok().body(books);
    }

    @GetMapping(value = "/all")
    public ResponseEntity<List<Book>> findAll(){
        List<Book> books = service.findAll();
        return ResponseEntity.ok().body(books);
    }

    //update
    @PutMapping(value = "/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book book){
        Book book1 = service.update(id, book);
        return ResponseEntity.ok().body(book1);
    }

    //delete
    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok().build();
    }

}
