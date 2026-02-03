package com.dev.library.service;

import com.dev.library.dto.exceptions.NoSuchElementException;
import com.dev.library.model.User;
import com.dev.library.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;

    //create
    public User insert(User user){
        return repository.save(user);
    }

    //read
    public User findById(Long id){
        Optional<User> user = repository.findById(id);
        return user.orElseThrow(() -> new NoSuchElementException(id));
    }

    public List<User> findByNameContainingCase(String name){
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<User> findAll(){
        return repository.findAll();
    }

    //update
    public User update(Long id, User user){
        try {
            User u1 = repository.getReferenceById(id);
            updateDatabase(u1, user);
            return repository.save(u1);
        }catch(EntityNotFoundException e){
            throw new com.dev.library.dto.exceptions.EntityNotFoundException(id);
        }
    }

    public void updateDatabase(User u1, User u2){
        u1.setName(u2.getName());
        u1.setPassword(u2.getPassword());
    }

    //delete
    public void delete(Long id, User user){
        try {
            User user1 = repository.getReferenceById(id);
            repository.delete(user1);
        }catch(DataIntegrityViolationException e){
            throw new com.dev.library.dto.exceptions.DataIntegrityViolationException(id);
        }
    }
}
