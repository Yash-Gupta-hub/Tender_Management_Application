package com.tcs.tendermanagementapplication.service;

import com.tcs.tendermanagementapplication.model.UserModel;
import com.tcs.tendermanagementapplication.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoginService implements UserDetailsService {
    @Autowired
    UserRepo userRepo;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        UserModel userModel = userRepo.findByEmail(email);
        if (userModel == null) {

            throw new UsernameNotFoundException("User does not exist with this email");

        }

        List<GrantedAuthority> authorityList = getAuthority(userModel.getRoles().getRoleName());


        return  new User(userModel.getEmail(), userModel.getPassword(), authorityList);

    }
    public List<GrantedAuthority> getAuthority(String role){

        return List.of(new SimpleGrantedAuthority(role));
    }
}

