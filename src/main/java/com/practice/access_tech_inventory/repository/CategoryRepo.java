package com.practice.access_tech_inventory.repository;

import com.practice.access_tech_inventory.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepo extends JpaRepository<Category, Long> {
}
