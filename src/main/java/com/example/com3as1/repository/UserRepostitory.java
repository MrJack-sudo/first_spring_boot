package com.example.com3as1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.com3as1.entities.User;

public interface UserRepostitory extends JpaRepository<User, Long> {

}
