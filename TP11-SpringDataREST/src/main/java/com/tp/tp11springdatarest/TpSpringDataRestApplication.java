package com.tp.tp11springdatarest;

import com.tp.tp11springdatarest.entities.Category;
import com.tp.tp11springdatarest.entities.Item;
import com.tp.tp11springdatarest.repository.CategoryRepository;
import com.tp.tp11springdatarest.repository.ItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.math.BigDecimal;

@SpringBootApplication
public class TpSpringDataRestApplication {

    public static void main(String[] args) {
        SpringApplication.run(TpSpringDataRestApplication.class, args);
    }

    /*@Bean
    CommandLineRunner start(CategoryRepository categoryRepository,
                            ItemRepository itemRepository,
                            RepositoryRestConfiguration restConfiguration) {
        return args -> {
            // Permet d’afficher les IDs dans les réponses JSON de Spring Data REST
            restConfiguration.exposeIdsFor(Category.class, Item.class);

            // Création de quelques catégories
            Category c1 = categoryRepository.save(new Category(null, "ELEC", "Électronique", null));
            Category c2 = categoryRepository.save(new Category(null, "BOOK", "Livres", null));
            Category c3 = categoryRepository.save(new Category(null, "FOOD", "Alimentation", null));

            // Création d’items
            itemRepository.save(new Item(null, "SKU001", "Smartphone Samsung", new BigDecimal("299.99"), 15, c1));
            itemRepository.save(new Item(null, "SKU002", "Ordinateur HP", new BigDecimal("699.00"), 8, c1));
            itemRepository.save(new Item(null, "SKU003", "Le Petit Prince", new BigDecimal("12.50"), 50, c2));
            itemRepository.save(new Item(null, "SKU004", "Pâtes Barilla", new BigDecimal("1.75"), 200, c3));

            System.out.println("✅ Données de test insérées avec succès !");
        };
    }*/
}
