package com.example.projetomuseutrezedemaio.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import java.net.URL;

public class LeitorController {

    @FXML private Label lblBemVindo;

    @FXML
    private void abrirFeed() {
        trocarTela("FeedNoticias.fxml", "Feed de Notícias");
    }

    @FXML
    private void abrirEditarPerfil() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditarPerfil.fxml"));
            Parent root = loader.load();

            EditarPerfilController controller = loader.getController();
            controller.setTelaAnterior("/view/TelaLeitor.fxml");

            Stage stage = (Stage) lblBemVindo.getScene().getWindow();
            stage.setScene(new Scene(root));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void sair() {
        trocarTela("Login.fxml", "Login");
    }

    private void trocarTela(String fxml, String titulo) {
        try {
            URL resource = getClass().getResource("/view/" + fxml);

            Parent root = FXMLLoader.load(resource);

            Stage stage = (Stage) lblBemVindo.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(titulo);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}