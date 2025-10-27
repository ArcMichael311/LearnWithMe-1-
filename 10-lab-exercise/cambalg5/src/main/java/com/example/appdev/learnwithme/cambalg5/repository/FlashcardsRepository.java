package com.example.appdev.learnwithme.cambalg5.repository;

import com.example.appdev.learnwithme.cambalg5.entity.FlashcardsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlashcardsRepository extends JpaRepository<FlashcardsEntity, Long> {

	java.util.List<FlashcardsEntity> findByDeckId(Long deckId);

}
