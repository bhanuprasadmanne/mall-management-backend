package com.mall.mallmgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mall.mallmgmt.entity.Item;

public interface ItemRepository extends JpaRepository<Item, Long> {
}