package com.meuprojeto.estoque.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/produtos-form")
    public String form() {
        return "produtos";
    }
}
