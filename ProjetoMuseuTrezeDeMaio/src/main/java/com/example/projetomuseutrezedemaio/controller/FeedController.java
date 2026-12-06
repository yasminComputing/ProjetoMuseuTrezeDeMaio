package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.NoticiasModel;
import com.example.projetomuseutrezedemaio.repository.NoticiaDAO;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.SQLException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FeedController {

    @FXML private ComboBox<String> cmbCategoria;
    @FXML private VBox listaNoticias;

    private final List<NoticiasModel> noticias = new ArrayList<>();
    private String telaAnterior;

    public void setTelaAnterior(String telaAnterior) {
        this.telaAnterior = telaAnterior;
    }
        @FXML
        public void initialize() {
            cmbCategoria.getItems().add("Todas");
            cmbCategoria.setValue("Todas");

            carregarNoticias();

            cmbCategoria.valueProperty().addListener((obs, antigo, novo) -> {filtrarNoticias();});
        }

    private void carregarNoticias() {
        try {
            NoticiaDAO dao = new NoticiaDAO();

            noticias.clear();
            noticias.addAll(dao.listarPublicadas());

            for (NoticiasModel noticia : noticias) {
                if (noticia.getCategoria_id() != null) {
                    String categoria = noticia.getCategoria_id().getNome();
                    if (!cmbCategoria.getItems().contains(categoria)) {
                        cmbCategoria.getItems().add(categoria);
                    }
                }
            }
            filtrarNoticias();
        } catch (Exception e) {
            e.printStackTrace();
            listaNoticias.getChildren().clear();
            listaNoticias.getChildren().add(new Label("Erro ao carregar as notícias."));
        }
    }
    private void filtrarNoticias() {
        listaNoticias.getChildren().clear();
        String categoriaSelecionada = cmbCategoria.getValue();

        for (NoticiasModel noticia : noticias) {
            String categoria = "";
            if (noticia.getCategoria_id() != null) {
                categoria = noticia.getCategoria_id().getNome();
            }
            if (categoriaSelecionada == null||categoriaSelecionada.equals("Todas")||categoria.equals(categoriaSelecionada)) {
                exibirNoticia(noticia);
            }
        }
        if (listaNoticias.getChildren().isEmpty()) {
            listaNoticias.getChildren().add(new Label("Nenhuma notícia encontrada."));
        }
    }
    private void exibirNoticia(NoticiasModel noticia) {

        VBox cartao = new VBox(8);
        cartao.getStyleClass().add("card");

        Label titulo = new Label(noticia.getTitulo());
        titulo.setWrapText(true);
        titulo.getStyleClass().add("subtitulo");

        Label categoria = new Label("Categoria: " + (noticia.getCategoria_id() != null ? noticia.getCategoria_id().getNome() : "Sem categoria"));

        Label resumo = new Label(noticia.getResumo());
        resumo.setWrapText(true);

        Label autor = new Label("Autor: " + noticia.getAutor());

        String data = "";
        if (noticia.getData_publicacao() != null) {
            data = noticia.getData_publicacao().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        }
        Label dataPublicacao = new Label("Publicado em: " + data);

        Button btnVisualizar = new Button("LER NOTÍCIA");
        btnVisualizar.getStyleClass().add("botao-entrar");
        btnVisualizar.setOnAction(e -> abrirNoticia(noticia));

        cartao.getChildren().addAll(titulo, categoria, resumo, autor, dataPublicacao, btnVisualizar);

        listaNoticias.getChildren().add(cartao);
    }
    private void abrirNoticia(NoticiasModel noticia) {
        try {
            URL caminho = getClass().getResource("/view/VisualizarNoticia.fxml");

            FXMLLoader loader = new FXMLLoader(caminho);
            Parent root = loader.load();

            FeedNoticiaController controller = loader.getController();
            controller.carregarNoticia(noticia);

            Stage stage = (Stage) listaNoticias.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Visualizar Notícia");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void voltar() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(telaAnterior));
            Stage stage = (Stage) listaNoticias.getScene().getWindow();
            stage.setScene(new Scene(root));

            stage.setTitle("Museu Treze de Maio");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
