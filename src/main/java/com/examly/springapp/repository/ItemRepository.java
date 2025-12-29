package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Item;

public interface ItemRepository extends JpaRepository<Item, Integer> {
}
