package com.coffeshop.coffee_shop_api.controller;

import com.coffeshop.coffee_shop_api.constant.ApiConstant;
import com.coffeshop.coffee_shop_api.dto.ApiResponse;
import com.coffeshop.coffee_shop_api.dto.MenuItemRequest;
import com.coffeshop.coffee_shop_api.dto.UpdateMenuItem;
import com.coffeshop.coffee_shop_api.entity.MenuItem;
import com.coffeshop.coffee_shop_api.service.MenuItemService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/menu-items")
public class MenuItemController {

    private final MenuItemService menuItemService;

    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<MenuItem>>> getAll() {
        List<MenuItem> items = menuItemService.getAll();
        ApiResponse<List<MenuItem>> body = new ApiResponse<>(ApiConstant.STATUS_SUCCESS, items, ApiConstant.MSG_GET_ALL_SUCCESS);
        return ResponseEntity.ok(body);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<MenuItem>> create(@RequestBody @Validated MenuItemRequest request) {
        MenuItem saved = menuItemService.create(request);
        ApiResponse<MenuItem> body = new ApiResponse<>(ApiConstant.STATUS_SUCCESS, saved, ApiConstant.MSG_CREATE_SUCCESS);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<MenuItem>> update(@PathVariable Long id, @RequestBody @Validated UpdateMenuItem update) {
        MenuItem saved = menuItemService.update(id, update);
        ApiResponse<MenuItem> body = new ApiResponse<>(ApiConstant.STATUS_SUCCESS, saved, ApiConstant.MSG_UPDATE_SUCCESS);
        return ResponseEntity.ok(body);
    }

    @GetMapping(value = "/export", produces = MediaType.TEXT_PLAIN_VALUE)
    public ResponseEntity<byte[]> exportTxt() {
        List<MenuItem> items = menuItemService.getAll();
        StringBuilder sb = new StringBuilder();
        sb.append(ApiConstant.EXPORT_TITLE).append('\n');
        for (MenuItem item : items) {
            sb.append(item.getName()).append('|')
                    .append(item.getDescription() == null ? "" : item.getDescription()).append('|')
                    .append(item.getCategory()).append('|')
                    .append(item.getPrice()).append('|')
                    .append(item.getIsAvailable()).append('\n');
        }
        byte[] bytes = sb.toString().getBytes(StandardCharsets.UTF_8);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + ApiConstant.EXPORT_FILE_NAME);
        return new ResponseEntity<>(bytes, headers, HttpStatus.OK);
    }
}

