package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Item;
import com.examly.springapp.repository.AdminRepository;
import java.util.List;
import java.util.Optional;

@Service
public class AdminServiceImpl implements AdminService {
    
    @Autowired
    private AdminRepository adminRepository;
    
    @Override
    public Item save(Item item) {
        return adminRepository.save(item);
    }
    
    @Override
    public List<Item> findAll() {
        return adminRepository.findAll();
    }
    
    @Override
    public Optional<Item> findById(Long id) {
        return adminRepository.findById(id);
    }
    
    @Override
    public void deleteById(Long id) {
        adminRepository.deleteById(id);
    }
}