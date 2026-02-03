package com.dev.library.service;

import com.dev.library.dto.exceptions.NoSuchElementException;
import com.dev.library.model.Author;
import com.dev.library.repository.AuthorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository repository;

    //create
    public Author insert(Author author){
        return repository.save(author);
    }

    //read
    public Author findById(Long id){
        Optional<Author> author = repository.findById(id);
        return author.orElseThrow(() -> new NoSuchElementException(id));
    }

    public List<Author> findByNameContainingIgnoreCase(String name){
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Author> findAll(){
        return repository.findAll();
    }

    //update
    public Author update(Long id, Author author){
        try{
            Author a1 = repository.getReferenceById(id);
            updateAuthor(a1, author);
            return repository.save(a1);
        }catch(EntityNotFoundException e){
            throw new com.dev.library.dto.exceptions.EntityNotFoundException(id);
        }
    }

    public void updateAuthor(Author a1, Author a2){
        a1.setName(a2.getName());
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
