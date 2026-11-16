package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import  jakarta.persistence.Column;

@Table (name = "carros")
@Entity 
public class CarroEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String marca;
    private Double preco;
    private Integer ano;

    //O length é so de teste, depois eu mudo ;)
    @Column(name = "img_url", length = 10000000)
    private String imgUrl;

    public CarroEntity(){
        
    }

    public CarroEntity(Long id, String nome, String marca, Double preco, Integer ano, String imgUrl) {
        this.id = id;
        this.nome = nome;
        this.marca = marca;
        this.preco = preco;
        this.ano = ano;
        this.imgUrl = imgUrl;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    
}
