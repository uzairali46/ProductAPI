package com.RoleBasedProductAPI.SpringBoot.controller;

import com.RoleBasedProductAPI.SpringBoot.entity.User;
import com.RoleBasedProductAPI.SpringBoot.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    final private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")

    public String createUser(@RequestBody User userRequest){
        return userService.createUser(userRequest);

    }

    @GetMapping("/get/All")
    public List<User> GetAll(){

       return userService.getAllUser();

    }

    @PutMapping("/update/{id}")
    public User update(@PathVariable Long id,@RequestBody User userRequest){
        return userService.updateUser(id,userRequest);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {

       return  userService.deleteUser(id);

        }

}

