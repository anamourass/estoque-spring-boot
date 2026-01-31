package com.meuprojeto.estoque.repository;

import com.meuprojeto.estoque.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
