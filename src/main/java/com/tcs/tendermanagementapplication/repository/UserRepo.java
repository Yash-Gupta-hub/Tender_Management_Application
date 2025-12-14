package com.tcs.tendermanagementapplication.repository;

import com.tcs.tendermanagementapplication.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserModel, Integer> {
    UserModel findByEmail(String email);
}
