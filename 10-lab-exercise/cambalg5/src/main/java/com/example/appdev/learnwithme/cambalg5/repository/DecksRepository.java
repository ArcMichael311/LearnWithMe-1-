package com.example.appdev.learnwithme.cambalg5.repository;

import com.example.appdev.learnwithme.cambalg5.entity.DecksEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DecksRepository extends JpaRepository<DecksEntity, Long> {

}
