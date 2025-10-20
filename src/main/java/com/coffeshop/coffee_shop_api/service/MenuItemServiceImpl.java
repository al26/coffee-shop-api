package com.coffeshop.coffee_shop_api.service;

import com.coffeshop.coffee_shop_api.constant.ApiConstant;
import com.coffeshop.coffee_shop_api.dto.MenuItemRequest;
import com.coffeshop.coffee_shop_api.dto.UpdateMenuItem;
import com.coffeshop.coffee_shop_api.entity.MenuItem;
import com.coffeshop.coffee_shop_api.exception.MenuItemNotFoundException;
import com.coffeshop.coffee_shop_api.repository.MenuItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemServiceImpl implements MenuItemService {

    private final MenuItemRepository menuItemRepository;

    public MenuItemServiceImpl(MenuItemRepository menuItemRepository) {
        this.menuItemRepository = menuItemRepository;
    }

    @Override
    public List<MenuItem> getAll() {
        return menuItemRepository.findAll();
    }

    @Override
    public MenuItem create(MenuItemRequest request) {
        MenuItem entity = new MenuItem();
        entity.setName(request.getName());
        entity.setCategory(request.getCategory());
        entity.setPrice(request.getPrice());
        if (request.getIsAvailable() != null) {
            entity.setIsAvailable(request.getIsAvailable());
        }
        entity.setDescription(request.getDescription());
        return menuItemRepository.save(entity);
    }

    @Override
    public MenuItem update(Long id, UpdateMenuItem update) {
        MenuItem entity = menuItemRepository.findById(id)
                .orElseThrow(() -> new MenuItemNotFoundException(id));
        entity.setPrice(update.getPrice());
        entity.setIsAvailable(update.getIsAvailable());
        return menuItemRepository.save(entity);
    }
}

