package com.meuprojeto.estoque.repository;

import com.meuprojeto.estoque.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
