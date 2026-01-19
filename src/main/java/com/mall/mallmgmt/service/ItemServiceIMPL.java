package com.mall.mallmgmt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mall.mallmgmt.entity.Item;
import com.mall.mallmgmt.repository.ItemRepository;

@Service
public class ItemServiceIMPL {

    @Autowired
    private ItemRepository itemRepository;

    // Save Item
    public Item saveItem(Item item) {
        return itemRepository.save(item);
    }

    // Get all Items
    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    // Get Item by ID
    public Item getItemById(Long id) {
        return itemRepository.findById(id).orElse(null);
    }
}
