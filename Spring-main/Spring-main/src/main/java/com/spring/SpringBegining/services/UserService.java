package com.spring.SpringBegining.services;

import com.spring.SpringBegining.model.Users;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


public interface UserService {

    public List<Users> findAll();

    public Optional<Users> findById(int id);
    public void save(Users user);
    public void deleteById(int id);
    public List<Users> findByName(String name);


}
