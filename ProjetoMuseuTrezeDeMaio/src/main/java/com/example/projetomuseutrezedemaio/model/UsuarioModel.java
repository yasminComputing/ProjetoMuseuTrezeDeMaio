package com.example.projetomuseutrezedemaio.model;

import java.util.Objects;

public class UsuarioModel {
    private int id;
    private String nome;
    private String email;
    private String senha;

    private Perfil perfil_acesso;
    private boolean ativo;

    public Perfil getPerfil_Acesso() {
        return perfil_acesso;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil_acesso = perfil;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UsuarioModel that = (UsuarioModel) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return id + " " + nome + " " + perfil_acesso+ " " + (ativo ? "Ativo" : "Inativo");
    }
}
