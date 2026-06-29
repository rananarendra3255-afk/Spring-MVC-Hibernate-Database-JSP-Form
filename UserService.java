package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dao.UserDao;
import com.entity.User;

@Service
@Transactional
public class UserService {

    @Autowired
    private UserDao userDao;

    public int createUser(User user) {

        userDao.saveUser(user);   // Database me save

        return user.getId();      // Generated ID return
    }
}