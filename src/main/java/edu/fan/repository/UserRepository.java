package edu.fan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import edu.fan.entities.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	
}
