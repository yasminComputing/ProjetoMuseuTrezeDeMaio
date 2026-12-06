package com.example.projetomuseutrezedemaio.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class NoticiasModel {
    private int id;
    private String  titulo;
    private String resumo;
    private String texto;
    private String nome_capa_imagem;
    private String autor;
    private UsuarioModel usuario_id;
    private CategoriaModel categoria_id;
    private LocalDateTime data_publicacao;
    private Situacao situacao;
    private boolean destaque;

    public String getNome_capa_imagem() {
        return nome_capa_imagem;
    }

    public void setNome_capa_imagem(String nome_capa_imagem) {
        this.nome_capa_imagem = nome_capa_imagem;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getResumo() {
        return resumo;
    }

    public void setResumo(String resumo) {
        this.resumo = resumo;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public UsuarioModel getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(UsuarioModel usuario_id) {
        this.usuario_id = usuario_id;
    }

    public CategoriaModel getCategoria_id() {
        return categoria_id;
    }

    public void setCategoria_id(CategoriaModel categoria_id) {
        this.categoria_id = categoria_id;
    }

    public LocalDateTime getData_publicacao() {
        return data_publicacao;
    }

    public void setData_publicacao(LocalDateTime data_publicacao) {
        this.data_publicacao = data_publicacao;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

    public boolean isDestaque() {
        return destaque;
    }

    public void setDestaque(boolean destaque) {
        this.destaque = destaque;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        NoticiasModel that = (NoticiasModel) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
