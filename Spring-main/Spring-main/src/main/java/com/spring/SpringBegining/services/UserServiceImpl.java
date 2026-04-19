package com.spring.SpringBegining.services;

import com.spring.SpringBegining.model.Data;
import com.spring.SpringBegining.model.Users;
import com.spring.SpringBegining.repositories.UserRepo;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.annotation.RequestScope;

import java.util.List;
import java.util.Optional;


//@Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
//@Scope("prototype")
@Service("usi")
public class UserServiceImpl implements UserService {


    UserRepo userRepo;

   public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
        Data.hasCodeOfBean.add(this.hashCode());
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
