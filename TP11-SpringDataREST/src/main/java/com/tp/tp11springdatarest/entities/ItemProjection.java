package com.tp.tp11springdatarest.entities;

import com.tp.tp11springdatarest.entities.Item;
import com.tp.tp11springdatarest.entities.Category;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "itemView", types = Item.class)
public interface ItemProjection {
    String getSku();
    String getName();
    java.math.BigDecimal getPrice();
    int getStock();
    Category getCategory(); // pour afficher aussi la catégorie de l'item
}
