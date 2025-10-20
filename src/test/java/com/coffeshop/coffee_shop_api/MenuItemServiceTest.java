package com.coffeshop.coffee_shop_api;

import com.coffeshop.coffee_shop_api.dto.MenuItemRequest;
import com.coffeshop.coffee_shop_api.entity.Category;
import com.coffeshop.coffee_shop_api.entity.MenuItem;
import com.coffeshop.coffee_shop_api.repository.MenuItemRepository;
import com.coffeshop.coffee_shop_api.service.MenuItemService;
import com.coffeshop.coffee_shop_api.service.MenuItemServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class MenuItemServiceTest {

    @Test
    void createMenuItem_savesEntity() {
        MenuItemRepository repo = Mockito.mock(MenuItemRepository.class);
        MenuItemService service = new MenuItemServiceImpl(repo);

        MenuItemRequest req = new MenuItemRequest();
        req.setName("Cappuccino");
        req.setCategory(Category.COFFEE);
        req.setPrice(45000.0);
        req.setIsAvailable(true);
        req.setDescription("Espresso with steamed milk foam");

        when(repo.save(any(MenuItem.class))).thenAnswer(inv -> {
            MenuItem m = inv.getArgument(0);
            m.setId(1L);
            return m;
        });

        MenuItem saved = service.create(req);

        ArgumentCaptor<MenuItem> captor = ArgumentCaptor.forClass(MenuItem.class);
        verify(repo, times(1)).save(captor.capture());
        MenuItem toSave = captor.getValue();
        assertEquals("Cappuccino", toSave.getName());
        assertEquals(Category.COFFEE, toSave.getCategory());
        assertEquals(45000.0, toSave.getPrice());
        assertTrue(toSave.getIsAvailable());
        assertEquals("Espresso with steamed milk foam", toSave.getDescription());

        assertNotNull(saved.getId());
    }
}

