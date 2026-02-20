package com.learn.user.service.services;

import com.learn.user.service.entities.User;

import java.util.List;

public interface UserService {

    //create

    User saveUser(User user);

    //get all user
    List<User> getAllUser();

    //get single user of given userId
    User getUser(String userId);

    //delete
    void delete(String userId);

    //update
    User updateUser(User user, String userId);

}
