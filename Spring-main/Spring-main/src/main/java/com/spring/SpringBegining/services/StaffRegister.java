package com.spring.SpringBegining.services;

import com.spring.SpringBegining.model.Users;
import com.spring.SpringBegining.repositories.UserRepo;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service("sr")
public class StaffRegister implements UserService {

    @PostConstruct
            public void init(){
        System.out.println("StaffRegister init");
    }


    @PreDestroy
            public void destroy(){
        System.out.println("StaffRegister destroy");
    }
    UserRepo  userRepo;
    StaffRegister(UserRepo  userRepo){
        this.userRepo=userRepo;
    }

    @Override
    public List<Users> findAll() {
        return userRepo.findAll();
    }

    @Override
    public Optional<Users> findById(int id) {
        return userRepo.findById(id);
    }

    @Override
    public void save(Users user) {
        userRepo.save(user);
    }

    @Override
    public void deleteById(int id) {
        userRepo.deleteById(id);
    }

    @Override
    public List<Users> findByName(String name) {
        return userRepo.findByName(name);
    }
}
