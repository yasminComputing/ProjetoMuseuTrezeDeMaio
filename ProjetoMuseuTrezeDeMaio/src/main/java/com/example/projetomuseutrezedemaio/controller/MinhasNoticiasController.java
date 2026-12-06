package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.*;
import com.example.projetomuseutrezedemaio.repository.NoticiaDAO;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;


import java.util.List;

public class MinhasNoticiasController {

    @FXML private TableView<NoticiasModel> tabelaNoticias;
    @FXML private TableColumn<NoticiasModel, String> colTitulo;
    @FXML private TableColumn<NoticiasModel, String> colCategoria;
    @FXML private TableColumn<NoticiasModel, String> colSituacao;

    @FXML private Label lblMensagem;

    private NoticiaDAO noticiaDAO = new NoticiaDAO();

    @FXML
    public void initialize() {

        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));

        colCategoria.setCellValueFactory(dado -> {
            if (dado.getValue().getCategoria_id() != null) {
                return new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getCategoria_id().getNome()
                );
            }
            return new javafx.beans.property.SimpleStringProperty("Sem categoria");
        });

        colSituacao.setCellValueFactory(dado -> {
            if (dado.getValue().getSituacao() != null) {
                return new javafx.beans.property.SimpleStringProperty(
                        dado.getValue().getSituacao().name()
                );}
            return new javafx.beans.property.SimpleStringProperty("Não definida");
        });

        carregarNoticias();
    }
    @FXML
    public void carregarNoticias() {
        UsuarioModel usuario = Sessao.getUsuarioLogado();
        if (usuario == null) {
            lblMensagem.setText("Usuário não encontrado!");
            return;
        }
        try {
            List<NoticiasModel> noticias =
                    noticiaDAO.listarPorUsuario(usuario.getId());

            tabelaNoticias.setItems(FXCollections.observableArrayList(noticias));

            lblMensagem.setText(noticias.size() + " notícia(s) encontrada(s).");
        } catch (Exception e) {
            lblMensagem.setText("Erro ao carregar notícias!");
            e.printStackTrace();
        }
    }
    @FXML
    private void editarNoticia() {

        NoticiasModel noticiaSelecionada = tabelaNoticias.getSelectionModel().getSelectedItem();
        if (noticiaSelecionada == null) {
            lblMensagem.setText("Selecione uma notícia para editar!");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditarNoticias.fxml"));
            Parent root = loader.load();

            EditarNoticiaController controller = loader.getController();

            controller.setNoticia(noticiaSelecionada);

            Stage stage = (Stage) tabelaNoticias.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Editar Notícia");
            stage.show();
        } catch (Exception e) {
            lblMensagem.setText("Erro ao abrir edição da notícia!");
            e.printStackTrace();
        }
    }
    @FXML
    private void voltar() {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/TelaEditor.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) lblMensagem.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Área do Editor");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
