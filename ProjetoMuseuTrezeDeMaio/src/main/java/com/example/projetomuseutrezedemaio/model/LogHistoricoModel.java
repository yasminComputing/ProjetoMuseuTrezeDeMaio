package com.example.projetomuseutrezedemaio.model;

import java.time.LocalDateTime;

public class LogHistoricoModel {
    private int id;
    private UsuarioModel usuario_id;
    private String acao;
    private String entidade;
    private Integer entidade_id;
    private String descricao;
    private LocalDateTime data_hora;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public UsuarioModel getUsuario_id() {
        return usuario_id;
    }

    public void setUsuario_id(UsuarioModel usuario_id) {
        this.usuario_id = usuario_id;
    }

    public String getAcao() {
        return acao;
    }

    public void setAcao(String acao) {
        this.acao = acao;
    }

    public String getEntidade() {
        return entidade;
    }

    public void setEntidade(String entidade) {
        this.entidade = entidade;
    }

    public Integer getEntidade_id() {
        return entidade_id;
    }

    public void setEntidade_id(Integer entidade_id) {
        this.entidade_id = entidade_id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getData_hora() {
        return data_hora;
    }

    public void setData_hora(LocalDateTime data_hora) {
        this.data_hora = data_hora;
    }
}
