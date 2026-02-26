package com.ashokit.miniproject3.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.miniproject3.entity.UserManagement;

public interface UserManagementRepo extends JpaRepository<UserManagement,Integer> {

}
