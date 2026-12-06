package com.example.projetomuseutrezedemaio.model;

public class Sessao {
    private static UsuarioModel usuarioLogado;

    public static UsuarioModel getUsuarioLogado() {
        return usuarioLogado;
    }

    public static void setUsuarioLogado(UsuarioModel usuario) {
        usuarioLogado = usuario;
    }

    public static void encerrar() {
        usuarioLogado = null;
    }
}
