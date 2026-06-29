package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.entity.User;

@Repository
public class UserDao {

    @Autowired
    private SessionFactory factory;

    public void saveUser(User user) {

        Session session = factory.getCurrentSession();

        session.persist(user);

        System.out.println("User Saved Successfully...");
    }
}