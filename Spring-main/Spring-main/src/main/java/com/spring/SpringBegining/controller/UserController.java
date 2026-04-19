package com.spring.SpringBegining.controller;

import com.spring.SpringBegining.SpringBeginingApplication;
import com.spring.SpringBegining.helper.RequestContext;
import com.spring.SpringBegining.model.Data;
import com.spring.SpringBegining.model.Users;
import com.spring.SpringBegining.services.UserService;
import com.spring.SpringBegining.services.UserServiceImpl;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController()
@RequestMapping("/api")
public class UserController {
    private final UserService  userService;
    //private final RequestContext   requestContext;
    UserController(@Qualifier("sr") UserService userService,RequestContext requestContext) {
        Data.hasCodeOfBean.add(userService.hashCode());
        this.userService = userService;
        //this.requestContext = requestContext;
        //Data.requestIds.add(this.requestContext.count);



    }


    @GetMapping("/getById/{id}")
    ResponseEntity<Optional<Users>> getUserById(@PathVariable int id) {

       return new ResponseEntity<>(userService.findById(id), HttpStatus.OK);
    }

    @GetMapping("/getByName/{name}")
    ResponseEntity<List<Users>> getUserByName(@PathVariable String name) {
        return new ResponseEntity<>(userService.findByName(name), HttpStatus.OK);
    }

    @GetMapping("/getAll")
    ResponseEntity<List<Users>> getAll() {
        return new ResponseEntity<>(userService.findAll(), HttpStatus.OK);
        }

        @PostMapping("/registerUser")
       ResponseEntity<String> registerUser(@RequestBody Users user) {
        return new ResponseEntity<>("User Reistered Successfully",HttpStatus.OK);
        }





}
