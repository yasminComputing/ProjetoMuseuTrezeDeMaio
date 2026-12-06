package com.example.projetomuseutrezedemaio.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class AdministradorController {

    @FXML private Button btnSair;
    @FXML private Button btnEditar;

    @FXML
    private void abrirUsuarios() {
        abrirEmNovaJanela("/view/GerenciarUsuarios.fxml", "Gerenciar Usuários");
    }

    @FXML
    private void abrirCategorias() {
        abrirEmNovaJanela("/view/CadastroCategorias.fxml", "Cadastrar Categorias");
    }

    @FXML
    private void abrirLogHistorico() {
        abrirEmNovaJanela("/view/LogHistorico.fxml", "Histórico de Ações");
    }

    @FXML
    private void editarPerfil() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditarPerfil.fxml"));
            Parent root = loader.load();

            EditarPerfilController controller = loader.getController();
            controller.setTelaAnterior("/view/TelaAdministrador.fxml");

            Stage stage = new Stage();
            stage.setTitle("Editar Perfil");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void abrirFeed() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/FeedNoticias.fxml"));
            Parent root = loader.load();

            FeedController controller = loader.getController();
            controller.setTelaAnterior("/view/TelaAdministrador.fxml");

            Stage stage = (Stage) btnEditar.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Feed de Notícias");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void sair() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Login.fxml"));
            Parent tela = loader.load();

            Stage stage = (Stage) btnSair.getScene().getWindow();
            stage.setScene(new Scene(tela));
        }catch(IOException ex){
            ex.printStackTrace();
        }
    }

    private void abrirEmNovaJanela(String caminhoFxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(caminhoFxml));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}