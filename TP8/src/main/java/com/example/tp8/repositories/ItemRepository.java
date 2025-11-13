package com.example.tp8.repositories;

import com.example.tp8.entities.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    Page<Item> findAll(Pageable pageable);

    Page<Item> findByCategoryId(Long categoryId, Pageable pageable);

    // Version avec JOIN FETCH pour éviter le problème N+1
    @Query("SELECT i FROM Item i JOIN FETCH i.category WHERE i.category.id = :categoryId")
    Page<Item> findByCategoryIdWithJoinFetch(@Param("categoryId") Long categoryId, Pageable pageable);

    @Query("SELECT i FROM Item i JOIN FETCH i.category")
    Page<Item> findAllWithJoinFetch(Pageable pageable);
}