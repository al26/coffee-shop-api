package com.coffeshop.coffee_shop_api.dto;

import com.coffeshop.coffee_shop_api.entity.Category;
import jakarta.validation.constraints.*;

public class MenuItemRequest {
    @NotBlank
    @Size(min = 3)
    private String name;

    @NotNull
    private Category category;

    @NotNull
    @Positive
    private Double price;

    private Boolean isAvailable = true;

    @Size(max = 200)
    private String description;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Boolean getIsAvailable() {
        return isAvailable;
    }

    public void setIsAvailable(Boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

