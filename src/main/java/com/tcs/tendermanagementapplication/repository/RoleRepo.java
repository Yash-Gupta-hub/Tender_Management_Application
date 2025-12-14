package com.tcs.tendermanagementapplication.repository;

import com.tcs.tendermanagementapplication.model.RoleModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepo extends JpaRepository<RoleModel, Integer> {
}
