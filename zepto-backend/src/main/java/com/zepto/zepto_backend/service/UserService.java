package com.zepto.zepto_backend.service;

import com.zepto.zepto_backend.enums.UserType;
import com.zepto.zepto_backend.models.User;
import com.zepto.zepto_backend.repositries.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

/*
It is a service class which is going to contain common logics of all types of user.
like App_Admin, WareHouse_Admin, Delivery_Partner
 */
@Service
public class UserService {

    @Autowired
    UserRepository userRepository;


    public User saveUser(User user){
        return this.userRepository.save(user);
    }

    public User getUserById(UUID userId){
        return this.userRepository.findById(userId).orElse(null);
    }

    public boolean isMaintUser(User user){
        return user.getUserType().equals(UserType.MAINT.toString());
    }

    public boolean isAppAdmin(User user){
        return user.getUserType().equals(UserType.ZEPTO_APP_ADMIN.toString());
    }


    public void updateUser(User user){
        userRepository.save(user);
    }
}
