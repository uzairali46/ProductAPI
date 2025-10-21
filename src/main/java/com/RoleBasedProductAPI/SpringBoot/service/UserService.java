package com.RoleBasedProductAPI.SpringBoot.service;


import com.RoleBasedProductAPI.SpringBoot.entity.User;
import com.RoleBasedProductAPI.SpringBoot.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserService {

    final private UserRepository userRepository;
       public UserService(UserRepository userRepository) {

           this.userRepository = userRepository;

          }



    public String createUser(User  userRequest){

        User user = new User();
        user.setUserName(userRequest.getUserName());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());

        userRepository.save(user);
        return "user created successfully";

    }

    public List<User> getAllUser(){

           return  userRepository.findAll();

         }


    public User updateUser(Long id,User userRequest) {

           User user = userRepository.findById(id).
                   orElseThrow(() -> new RuntimeException("user not found"));
        user.setUserName(userRequest.getUserName());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());

        return userRepository.save(user);

    }

    public String deleteUser(Long id) {

           userRepository.findById(id);
           return "deleted successfully";

    }
}