package com.nm068.workshop.dto;

import java.util.ArrayList;
import java.util.List;

import com.nm068.workshop.entities.Category;

public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String imgUrl;

    private List<CategoryDTO> categories = new ArrayList<>();

    public ProductDTO() {}

    public ProductDTO(Long id, String name, String description, Double price, String imgUrl) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.imgUrl = imgUrl;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Double getPrice() { return price; }
    public String getImgUrl() { return imgUrl; }
    public List<CategoryDTO> getCategories() { return categories; }

    public void addCategory(Category c) {
        categories.add(new CategoryDTO(c.getId(), c.getName()));
    }
}
