package com.mall.mallmgmt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mall.mallmgmt.entity.Item;
import com.mall.mallmgmt.service.ItemServiceIMPL;

@RestController
@RequestMapping("/items")
public class ItemController {

    @Autowired
    private ItemServiceIMPL itemService;

    // Create Item
    @PostMapping
    public Item createItem(@RequestBody Item item) {
        return itemService.saveItem(item);
    }

    // Get all Items
    @GetMapping
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }

    // Get Item by ID
    @GetMapping("/{id}")
    public Item getItemById(@PathVariable Long id) {
        return itemService.getItemById(id);
    }
}
