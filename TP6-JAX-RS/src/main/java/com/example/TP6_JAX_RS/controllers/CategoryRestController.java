package com.example.TP6_JAX_RS.controllers;

import com.example.TP6_JAX_RS.entities.Category;
import com.example.TP6_JAX_RS.entities.Item;
import com.example.TP6_JAX_RS.repositories.CategoryRepository;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryRestController {

    @Autowired
    private CategoryRepository categoryRepository;

    @GET
    public List<Category> getAll(@QueryParam("page") int page, @QueryParam("size") int size) {
        if (size <= 0) size = 20;
        return categoryRepository.findAll(PageRequest.of(page, size)).getContent();
    }

    @GET
    @Path("/{id}")
    public Category getById(@PathParam("id") Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    @POST
    public Category add(Category category) {
        return categoryRepository.save(category);
    }

    @PUT
    @Path("/{id}")
    public Category update(@PathParam("id") Long id, Category category) {
        Category c = categoryRepository.findById(id).orElse(null);
        if (c == null) return null;
        c.setName(category.getName());
        c.setCode(category.getCode());
        c.setUpdatedAt(java.time.LocalDateTime.now());
        return categoryRepository.save(c);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        categoryRepository.deleteById(id);
    }

    @GET
    @Path("/{id}/items")
    public List<Item> getItemsByCategory(@PathParam("id") Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        return category.getItems();
    }
}
