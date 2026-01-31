package com.meuprojeto.estoque.repository;

import com.meuprojeto.estoque.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
