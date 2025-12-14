package com.tcs.tendermanagementapplication.service;

import com.tcs.tendermanagementapplication.model.UserModel;
import com.tcs.tendermanagementapplication.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepo userRepo;

     public UserModel getUserByEmail(String email){

         UserModel userModel = userRepo.findByEmail(email);

         if(userModel == null){
             throw  new UsernameNotFoundException("User does not exist");
          }

         return userModel;

     }
}
