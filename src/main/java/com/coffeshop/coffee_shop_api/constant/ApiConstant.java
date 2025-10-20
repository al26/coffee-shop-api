package com.coffeshop.coffee_shop_api.constant;

public final class ApiConstant {
    private ApiConstant() {}

    public static final String STATUS_SUCCESS = "success";
    public static final String STATUS_ERROR = "error";

    public static final String MSG_GET_ALL_SUCCESS = "Menu items retrieved successfully";
    public static final String MSG_CREATE_SUCCESS = "Menu item created successfully";
    public static final String MSG_UPDATE_SUCCESS = "Menu item updated successfully";
    public static final String MSG_NOT_FOUND = "Menu item with id %d not found";

    public static final String EXPORT_FILE_NAME = "MENU_LIST.txt";
    public static final String EXPORT_TITLE = "COFFEE SHOP MENU LIST";
    public static final String CONTENT_TYPE_TEXT = "text/plain";
}

