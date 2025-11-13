package com.tp.tp11springdatarest.entities;

import com.tp.tp11springdatarest.entities.Category;
import org.springframework.data.rest.core.config.Projection;

@Projection(name = "categoryView", types = Category.class)
public interface CategoryProjection {
    String getCode();
    String getName();
}
