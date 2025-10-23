package com.example.appdev.learnwithme.cambalg5.repository;

import com.example.appdev.learnwithme.cambalg5.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserClass extends JpaRepository<UserEntity, Long> {
	Optional<UserEntity> findByEmail(String email);
}
