package com.dev.library.controller;

import com.dev.library.model.Loan;
import com.dev.library.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/loan")
public class LoanController {

    @Autowired
    private LoanService service;

    //create


    //read
    @GetMapping(value = "/{id}")
    public ResponseEntity<Loan> findById(@PathVariable Long id){
        Loan loan = service.findById(id);
        return ResponseEntity.ok().body(loan);
    }

    @GetMapping(value = "/all")
    public ResponseEntity<List<Loan>> findAll(){
        List<Loan> loans = service.findAll();
        return ResponseEntity.ok().body(loans);
    }
    //update


    //delete
}
