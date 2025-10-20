package com.coffeshop.coffee_shop_api.repository;

import com.coffeshop.coffee_shop_api.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {
}

