package com.tp.tp11springdatarest.repository;

import com.tp.tp11springdatarest.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource(path = "categories")
public interface CategoryRepository extends JpaRepository<Category, Long> {

    @RestResource(path = "byCode")
    List<Category> findByCode(@Param("code") String code);
}
