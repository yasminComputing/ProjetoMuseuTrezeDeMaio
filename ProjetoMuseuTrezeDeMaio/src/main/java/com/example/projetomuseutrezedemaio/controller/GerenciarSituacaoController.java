package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.*;
import com.example.projetomuseutrezedemaio.repository.LogHistoricoDAO;
import com.example.projetomuseutrezedemaio.repository.NoticiaDAO;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.util.List;

public class GerenciarSituacaoController {

    @FXML private TableView<NoticiasModel> tabelaNoticias;
    @FXML private TableColumn<NoticiasModel, String> colTitulo;
    @FXML private TableColumn<NoticiasModel, Situacao> colSituacao;
    @FXML private ComboBox<Situacao> cmbSituacao;
    @FXML private Label lblMensagem;

    private NoticiaDAO noticiaDAO = new NoticiaDAO();

    @FXML
    public void initialize() {
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colSituacao.setCellValueFactory(new PropertyValueFactory<>("situacao"));
        cmbSituacao.getItems().setAll(Situacao.values());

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
            List<NoticiasModel> noticias = noticiaDAO.listarPorUsuario(usuario.getId());

            tabelaNoticias.setItems(FXCollections.observableArrayList(noticias));
        } catch (Exception e) {
            lblMensagem.setText("Erro ao carregar notícias!");
            e.printStackTrace();
        }
    }

    @FXML
    private void salvarSituacao() {
        NoticiasModel noticia = tabelaNoticias.getSelectionModel().getSelectedItem();
        if (noticia == null) {
            lblMensagem.setText("Selecione uma notícia!");
            return;
        }
        Situacao situacao = cmbSituacao.getValue();

        if (situacao == null) {
            lblMensagem.setText("Selecione uma situação!");
            return;
        }

        noticia.setSituacao(situacao);

         if (noticiaDAO.atualizar(noticia)) {
            new LogHistoricoDAO().registrar(Sessao.getUsuarioLogado().getId(),"ARQUIVAR","NOTICIA", "Alterado a situação da notícia\"" + noticia.getTitulo() + "\" para " + situacao);

            lblMensagem.setText("Situação atualizada com sucesso!");
            tabelaNoticias.refresh();
        } else {

            lblMensagem.setText("Erro ao atualizar situação!");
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
