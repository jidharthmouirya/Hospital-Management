package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Item;

@Repository
public interface AdminRepository extends JpaRepository<Item, Long> {
}