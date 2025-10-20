package com.coffeshop.coffee_shop_api;

import com.coffeshop.coffee_shop_api.constant.ApiConstant;
import com.coffeshop.coffee_shop_api.controller.MenuItemController;
import com.coffeshop.coffee_shop_api.entity.Category;
import com.coffeshop.coffee_shop_api.entity.MenuItem;
import com.coffeshop.coffee_shop_api.service.MenuItemService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MenuItemControllerTest {

    @Test
    void getAll_returnsSuccessBody() {
        MenuItemService service = Mockito.mock(MenuItemService.class);
        MenuItemController controller = new MenuItemController(service);

        MenuItem m = new MenuItem();
        m.setId(1L);
        m.setName("Cappuccino");
        m.setPrice(45000.0);
        m.setCategory(Category.COFFEE);
        Mockito.when(service.getAll()).thenReturn(List.of(m));

        ResponseEntity<?> response = controller.getAll();
        assertEquals(200, response.getStatusCode().value());
        var body = (com.coffeshop.coffee_shop_api.dto.ApiResponse<?>) response.getBody();
        assertNotNull(body);
        assertEquals(ApiConstant.STATUS_SUCCESS, body.getStatus());
        assertEquals(ApiConstant.MSG_GET_ALL_SUCCESS, body.getMessage());
        assertTrue(body.getData() instanceof List<?>);
        assertEquals(1, ((List<?>) body.getData()).size());
    }
}

