package com.example.com3as1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.com3as1.entities.User;

@Repository
public interface UserRepostitory extends JpaRepository<User, Long> {

}
