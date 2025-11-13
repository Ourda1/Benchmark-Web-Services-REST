package com.tp.tp11springdatarest.repository;

import com.tp.tp11springdatarest.entities.Item;
import com.tp.tp11springdatarest.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource(path = "items")
public interface ItemRepository extends JpaRepository<Item, Long> {
    @RestResource(path = "byCategory")
    List<Item> findByCategory_Id(@Param("categoryId") Long categoryId);
}
