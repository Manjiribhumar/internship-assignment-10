package com.spring.SpringBegining.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.criteria.CriteriaBuilder;

@Entity
@Table(name = "userTable")
public class Users {


    @Id
    public Integer id;

    @Column(name = "name")
    public String name;

    @Column(name= "email")
    public String email;
}
