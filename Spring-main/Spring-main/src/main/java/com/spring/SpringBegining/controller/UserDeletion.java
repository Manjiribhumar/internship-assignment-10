package com.spring.SpringBegining.controller;

import com.spring.SpringBegining.model.Data;
import com.spring.SpringBegining.services.UserService;
import com.spring.SpringBegining.services.UserServiceImpl;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/delete")
public class UserDeletion {
    private final UserService userService;
    UserDeletion(@Qualifier("sr") UserService userService) {
        this.userService = userService;
        Data.hasCodeOfBean.add(this.userService.hashCode());
    }
    @DeleteMapping("/delete/{id}")
    ResponseEntity<String> deleteUser(@PathVariable int id) {
        return new ResponseEntity<>("User Deleted Successfully", HttpStatus.OK);
    }


}
