package com.example.projetomuseutrezedemaio.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.stage.Stage;
import javafx.event.ActionEvent;

public class EditorController {

    @FXML
    private void cadastrarNovaNoticia(ActionEvent event) {
        trocarTela(event, "CadastrarNoticia.fxml", "Nova Notícia");
    }
    @FXML
    private void abrirMinhasNoticias(ActionEvent event) {
        trocarTela(event, "MinhaNoticias.fxml", "Minhas Notícias");
    }
    @FXML
    private void gerenciarSituacao(ActionEvent event) {
        trocarTela(event, "GerenciarSituacao.fxml", "Publicar / Arquivar");
    }
    @FXML
    private void editarPerfil(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditarPerfil.fxml"));
            Parent root = loader.load();

            EditarPerfilController controller = loader.getController();
            controller.setTelaAnterior("/view/TelaEditor.fxml");

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Editar Meus Dados");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirLogHistorico() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/LogHistorico.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Histórico de Ações");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void sair(ActionEvent event) {
        trocarTela(event, "Login.fxml", "Login");
    }

    private void trocarTela(ActionEvent event, String arquivo, String titulo) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/" + arquivo));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle(titulo);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
