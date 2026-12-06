package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.Perfil;
import com.example.projetomuseutrezedemaio.model.Sessao;
import com.example.projetomuseutrezedemaio.model.UsuarioModel;
import com.example.projetomuseutrezedemaio.repository.UsuarioDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class UsuarioController {

    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenhaField;
    @FXML private Label lblMensagem;

    @FXML
    protected void onEntrar() {
        String email = txtEmail.getText().trim();
        String senha = txtSenhaField.getText();

        if (email.isEmpty() || senha.isEmpty()) {
            lblMensagem.setText("Preencha e-mail e senha.");
            return;
        }
        try {
            UsuarioDAO dao = new UsuarioDAO();
            UsuarioModel usuario = dao.fazerLogin(email, senha);
            if (usuario == null) {
                lblMensagem.setText("E-mail ou senha incorretos ou usuário desativado.");
                return;
            }
            Sessao.setUsuarioLogado(usuario);
            FXMLLoader loader = null;
            if (usuario.getPerfil_Acesso() == Perfil.ADMINISTRADOR) {
                loader = new FXMLLoader(getClass().getResource("/view/TelaAdministrador.fxml"));

            } else if (usuario.getPerfil_Acesso() == Perfil.EDITOR) {
                loader = new FXMLLoader(getClass().getResource("/view/TelaEditor.fxml"));

            } else if (usuario.getPerfil_Acesso() == Perfil.LEITOR) {
                loader = new FXMLLoader(getClass().getResource("/view/TelaLeitor.fxml"));
            }
            Parent root = loader.load();

            Stage stage = (Stage) txtEmail.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            lblMensagem.setText("Ocorreu erro ao tentar realizar login!");
        }
    }
}
