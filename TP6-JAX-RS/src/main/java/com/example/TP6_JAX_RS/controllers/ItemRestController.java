package com.example.TP6_JAX_RS.controllers;

import com.example.TP6_JAX_RS.entities.Category;
import com.example.TP6_JAX_RS.entities.Item;
import com.example.TP6_JAX_RS.repositories.CategoryRepository;
import com.example.TP6_JAX_RS.repositories.ItemRepository;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Path("/items")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ItemRestController {

    @Autowired
    private ItemRepository itemRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @GET
    public List<Item> getAll(@QueryParam("page") int page, @QueryParam("size") int size) {
        if (size <= 0) size = 50;
        return itemRepository.findAll(PageRequest.of(page, size)).getContent();
    }

    @GET
    @Path("/{id}")
    public Item getById(@PathParam("id") Long id) {
        return itemRepository.findById(id).orElse(null);
    }

    @GET
    @Path("/by-category")
    public List<Item> getByCategory(@QueryParam("categoryId") Long categoryId,
                                    @QueryParam("page") int page,
                                    @QueryParam("size") int size) {
        if (categoryId == null) return getAll(page, size);
        return itemRepository.findByCategoryId(categoryId, PageRequest.of(page, size)).getContent();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Item add(Item item) {
        if (item.getCategory() == null || item.getCategory().getId() == null) {
            throw new BadRequestException("Category must not be null and must have an id");
        }

        Category cat = categoryRepository.findById(item.getCategory().getId())
                .orElseThrow(() -> new NotFoundException("Category not found"));

        item.setCategory(cat);
        item.setUpdatedAt(LocalDateTime.now());

        return itemRepository.save(item);

    }

    @PUT
    @Path("/{id}")
    public Item update(@PathParam("id") Long id, Item item) {
        Item i = itemRepository.findById(id).orElse(null);
        if (i == null) return null;
        i.setName(item.getName());
        i.setPrice(item.getPrice());
        i.setStock(item.getStock());
        i.setUpdatedAt(java.time.LocalDateTime.now());
        return itemRepository.save(i);
    }

    @DELETE
    @Path("/{id}")
    public void delete(@PathParam("id") Long id) {
        itemRepository.deleteById(id);
    }
}
