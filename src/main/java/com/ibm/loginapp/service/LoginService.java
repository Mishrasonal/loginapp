package com.ibm.loginapp.service;

import com.ibm.loginapp.entity.User;

public interface LoginService {

    User registerUser(User user);

    boolean validateUser(String emailId, String password);

    User updateUser(User user);

    void deleteUserByEmail(String emailId)
;}
