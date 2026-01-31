package com.meuprojeto.estoque.controller;

import com.meuprojeto.estoque.model.Category;
import com.meuprojeto.estoque.repository.CategoryRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoryController {

    private final CategoryRepository repository;

    public CategoryController(CategoryRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Category> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Category salvar(@RequestBody Category category) {
        return repository.save(category);
    }
}
