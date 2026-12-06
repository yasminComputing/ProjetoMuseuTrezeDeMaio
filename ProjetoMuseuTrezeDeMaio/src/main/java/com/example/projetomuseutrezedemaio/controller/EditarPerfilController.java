package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.Sessao;
import com.example.projetomuseutrezedemaio.model.UsuarioModel;
import com.example.projetomuseutrezedemaio.repository.LogHistoricoDAO;
import com.example.projetomuseutrezedemaio.repository.UsuarioDAO;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.PasswordField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class EditarPerfilController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private Label lblMensagem;

    private String telaAnterior;

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    public void initialize() {
        UsuarioModel usuario = Sessao.getUsuarioLogado();

        if (usuario != null) {
            txtNome.setText(usuario.getNome());
            txtEmail.setText(usuario.getEmail());
        }
    }

    public void setTelaAnterior(String tela) {
        this.telaAnterior = tela;
    }

    @FXML
    private void salvarPerfil() {
        UsuarioModel usuario = Sessao.getUsuarioLogado();

        if (usuario == null) {
            lblMensagem.setText("Usuário não encontrado!");
            return;
        }

        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String senha = txtSenha.getText();

        if (nome.isEmpty() || email.isEmpty()) {
            lblMensagem.setText("Preencha o nome e o e-mail!");
            return;
        }

        try {
            usuario.setNome(nome);
            usuario.setEmail(email);

            usuarioDAO.atualizarPerfil(usuario);

            if (!senha.isEmpty()) {
                usuarioDAO.atualizarSenha(usuario.getId(), senha);
            }

            Sessao.setUsuarioLogado(usuario);

            new LogHistoricoDAO().registrar(usuario.getId(), "EDITAR", "USUARIO", "Atualizou o próprio perfil");

            lblMensagem.setText("Dados atualizados com sucesso!");
            txtSenha.clear();

        } catch (Exception e) {
            lblMensagem.setText("Erro ao atualizar os dados!");
            e.printStackTrace();
        }
    }
    @FXML
    private void voltar() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(telaAnterior));
            Stage stage = (Stage) lblMensagem.getScene().getWindow();

            stage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
