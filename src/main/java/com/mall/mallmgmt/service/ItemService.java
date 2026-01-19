package com.mall.mallmgmt.service;

import java.util.List;

import com.mall.mallmgmt.entity.Item;

public interface ItemService {
    Item saveItem(Item item);
    List<Item> getAllItems();
    Item getItemById(Long id);
}
