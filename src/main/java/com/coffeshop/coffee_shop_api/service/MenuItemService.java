package com.coffeshop.coffee_shop_api.service;

import com.coffeshop.coffee_shop_api.dto.MenuItemRequest;
import com.coffeshop.coffee_shop_api.dto.UpdateMenuItem;
import com.coffeshop.coffee_shop_api.entity.MenuItem;

import java.util.List;

public interface MenuItemService {
    List<MenuItem> getAll();
    MenuItem create(MenuItemRequest request);
    MenuItem update(Long id, UpdateMenuItem update);
}

