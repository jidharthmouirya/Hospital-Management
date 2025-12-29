package com.examly.springapp.service;

import com.examly.springapp.model.Item;
import java.util.List;
import java.util.Optional;

public interface AdminService {
    Item save(Item item);
    List<Item> findAll();
    Optional<Item> findById(Long id);
    void deleteById(Long id);
}