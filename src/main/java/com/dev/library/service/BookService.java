package com.dev.library.service;

import com.dev.library.dto.exceptions.NoSuchElementException;
import com.dev.library.model.Book;
import com.dev.library.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.apache.el.lang.ELArithmetic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    //create
    public Book insert(Book book){
        return repository.save(book);
    }

    //read
    public Book findById(Long id){
        Optional<Book> book = repository.findById(id);
        return book.orElseThrow(() -> new NoSuchElementException(id));
    }

    public List<Book> findAll(){
        return repository.findAll();
    }

    public List<Book> findByNameContainingIgnoreCase(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    //update
    public Book update(Long id, Book book){
        try {
            Book b1 = repository.getReferenceById(id);
            updateBook(b1, book);
            return repository.save(b1);
        }catch(EntityNotFoundException e){
            throw new com.dev.library.dto.exceptions.EntityNotFoundException(id);
        }
    }

    public void updateBook(Book b1, Book b2){
        b1.setStatus(b2.getStatus());
    }

    //delete
    public void delete(Long id){
        try{
            repository.deleteById(id);
        }catch(DataIntegrityViolationException e){
            throw new com.dev.library.dto.exceptions.DataIntegrityViolationException(id);
        }
    }
}
