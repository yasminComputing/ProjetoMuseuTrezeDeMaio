package com.example.projetomuseutrezedemaio.model;

import java.util.Objects;

public class CategoriaModel {
    private int id;
    private String nome_categoria;
    private String descricao;

    public CategoriaModel(){
    }
    public CategoriaModel(String nome,String descricao){
        this.nome_categoria = nome;
        this.descricao = descricao;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome_categoria;
    }

    public void setNome(String nome) {
        this.nome_categoria= nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CategoriaModel that = (CategoriaModel) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString(){
        return id + "- " + nome_categoria;
    }
}
