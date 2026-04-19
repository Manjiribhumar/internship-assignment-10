package com.spring.SpringBegining.repositories;

import com.spring.SpringBegining.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
    List<Users> findByName(String name);
}
