package com.example.PlacementManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.PlacementManagement.Entity.User;

public interface UserRepo extends JpaRepository<User,Integer> {
	

}
