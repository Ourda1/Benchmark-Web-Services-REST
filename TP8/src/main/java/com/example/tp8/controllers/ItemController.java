package com.example.tp8.controllers;

import com.example.tp8.entities.Item;
import com.example.tp8.repositories.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemRepository itemRepository;

    // GET /items?page=&size= : liste paginée
    @GetMapping
    public Page<Item> getItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size,
            @RequestParam(required = false) Boolean joinFetch) {

        if (Boolean.TRUE.equals(joinFetch)) {
            return itemRepository.findAllWithJoinFetch(PageRequest.of(page, size));
        }
        return itemRepository.findAll(PageRequest.of(page, size));
    }

    // GET /items/{id} : détail
    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable Long id) {
        return itemRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET /items?categoryId=&page=&size= : filtrage relationnel
    @GetMapping(params = "categoryId")
    public Page<Item> getItemsByCategory(
            @RequestParam Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) Boolean joinFetch) {

        if (Boolean.TRUE.equals(joinFetch)) {
            return itemRepository.findByCategoryIdWithJoinFetch(categoryId, PageRequest.of(page, size));
        }
        return itemRepository.findByCategoryId(categoryId, PageRequest.of(page, size));
    }

    // AJOUTEZ CETTE MÉTHODE - NE REMPLACEZ PAS L'AUTRE
    @GetMapping("/by-category")
    public Page<Item> getItemsByCategoryPath(
            @RequestParam Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(required = false) Boolean joinFetch) {

        // Même code que l'autre méthode
        if (Boolean.TRUE.equals(joinFetch)) {
            return itemRepository.findByCategoryIdWithJoinFetch(categoryId, PageRequest.of(page, size));
        }
        return itemRepository.findByCategoryId(categoryId, PageRequest.of(page, size));
    }

    // POST /items
    @PostMapping
    public Item createItem(@RequestBody Item item) {
        item.setUpdatedAt(LocalDateTime.now());
        return itemRepository.save(item);
    }

    // PUT /items/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item itemDetails) {
        return itemRepository.findById(id)
                .map(item -> {
                    item.setSku(itemDetails.getSku());
                    item.setName(itemDetails.getName());
                    item.setPrice(itemDetails.getPrice());
                    item.setStock(itemDetails.getStock());
                    item.setDescription(itemDetails.getDescription());
                    item.setUpdatedAt(LocalDateTime.now());
                    return ResponseEntity.ok(itemRepository.save(item));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /items/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        return itemRepository.findById(id)
                .map(item -> {
                    itemRepository.delete(item);
                    return ResponseEntity.ok().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}