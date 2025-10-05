package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String autor;
    private String isbn;
    private int preco;
    private String ano_publicacao;

    public Livro() {}

    public Livro(String titulo, String autor, String isbn, int preco, String ano_publicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.preco = preco;
        this.ano_publicacao = ano_publicacao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getPreco() { return preco; }
    public void setPreco(int preco) { this.preco = preco; }

    public String getAno_publicacao() { return ano_publicacao; }
    public void setAno_publicacao(String ano_publicacao) { this.ano_publicacao = ano_publicacao; }
}
