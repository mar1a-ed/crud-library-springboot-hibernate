package com.dev.library.service;

import com.dev.library.dto.exceptions.NoSuchElementException;
import com.dev.library.model.Loan;
import com.dev.library.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LoanService {

    @Autowired
    private LoanRepository repository;

    //create
    
    //read
    public Loan findById(Long id){
        Optional<Loan> loan = repository.findById(id);
        return loan.orElseThrow(() -> new NoSuchElementException(id));
    }

    public List<Loan> findAll(){
        return repository.findAll();
    }



}
