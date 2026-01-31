package com.meuprojeto.estoque.model;

import jakarta.persistence.*;

@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    private Integer quantidade;

    private Double preco;

    // getters e setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }
    @ManyToOne
    private Categoria categoria;

    public <Categoria> Categoria getCategoria() {
        return (Categoria) categoria;
    }

    public <Categoria> void setCategoria(Categoria categoria) {
        this.categoria = (com.meuprojeto.estoque.model.Categoria) categoria;
    }

}
