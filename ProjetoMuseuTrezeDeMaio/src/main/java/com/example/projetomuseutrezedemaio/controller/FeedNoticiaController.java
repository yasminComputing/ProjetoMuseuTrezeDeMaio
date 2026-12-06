
package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.NoticiasModel;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;

public class FeedNoticiaController {
    @FXML private Label lblTitulo;
    @FXML private Label lblCategoria;
    @FXML private Label lblAutor;
    @FXML private Label lblData;
    @FXML private Label lblResumo;
    @FXML private Label lblConteudo;
    @FXML private ImageView imgCapa;

    public void carregarNoticia(NoticiasModel noticia) {
        lblTitulo.setText(noticia.getTitulo());

        String nomeImagem = noticia.getNome_capa_imagem();
        if (nomeImagem != null && !nomeImagem.isEmpty()) {
            var caminho = getClass().getResource("/imagens/" + nomeImagem);

            if (caminho != null) {
                Image imagem = new Image(caminho.toExternalForm());
                imgCapa.setImage(imagem);
            } else {
                System.out.println("Imagem não encontrada: " + nomeImagem);
            }
        }
        if (noticia.getCategoria_id() != null) {
            lblCategoria.setText(noticia.getCategoria_id().getNome());
        } else {
            lblCategoria.setText("Sem categoria");
        }

        lblAutor.setText("Autor: " + noticia.getAutor());

        if (noticia.getData_publicacao() != null) {
            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            lblData.setText("Publicado em: " + noticia.getData_publicacao().format(formato));
        }
        lblResumo.setText(noticia.getResumo());
        lblConteudo.setText(noticia.getTexto());
    }

    @FXML
    private void voltar() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/view/FeedNoticias.fxml"));
            Stage stage = (Stage) lblTitulo.getScene().getWindow();

            stage.setScene(new Scene(root));
            stage.setTitle("Notícias do Museu Treze de Maio");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
