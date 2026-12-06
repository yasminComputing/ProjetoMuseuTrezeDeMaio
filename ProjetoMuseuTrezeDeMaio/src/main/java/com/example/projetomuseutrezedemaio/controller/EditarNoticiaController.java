package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.NoticiasModel;
import com.example.projetomuseutrezedemaio.model.CategoriaModel;
import com.example.projetomuseutrezedemaio.model.Sessao;
import com.example.projetomuseutrezedemaio.model.Situacao;
import com.example.projetomuseutrezedemaio.repository.LogHistoricoDAO;
import com.example.projetomuseutrezedemaio.repository.NoticiaDAO;
import com.example.projetomuseutrezedemaio.repository.CategoriaDAO;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class EditarNoticiaController {

    private NoticiasModel noticia;

    @FXML private Label lblMensagem;
    @FXML private TextField txtTitulo;
    @FXML private TextArea txtResumo;
    @FXML private TextArea txtTexto;

    @FXML private ComboBox<CategoriaModel> cmbCategoria;
    @FXML private ComboBox<Situacao> cmbSituacao;

    @FXML private CheckBox chkDestaque;
    @FXML private Button btnSelecionarImagem;
    @FXML private Label lblImagem;

    private File imagemSelecionada;

    @FXML
    public void initialize() {

        carregarCategorias();
        cmbSituacao.setItems(FXCollections.observableArrayList(Situacao.values()));
    }

    private void carregarCategorias() {
        try {
            CategoriaDAO dao = new CategoriaDAO();
            cmbCategoria.setItems(FXCollections.observableArrayList(dao.listar()));
        } catch (Exception e) {
            lblMensagem.setText("Erro ao carregar categorias!");
            e.printStackTrace();
        }
    }

    public void setNoticia(NoticiasModel noticia) {
        this.noticia = noticia;

        txtTitulo.setText(noticia.getTitulo());
        txtResumo.setText(noticia.getResumo());
        txtTexto.setText(noticia.getTexto());

        cmbCategoria.setValue(noticia.getCategoria_id());
        cmbSituacao.setValue(noticia.getSituacao());

        chkDestaque.setSelected(noticia.isDestaque());

        if (noticia.getNome_capa_imagem() != null) {
            lblImagem.setText(noticia.getNome_capa_imagem());
        }
    }
    @FXML
    private void onSalvar() {
        if (noticia == null) {
            lblMensagem.setText("Selecione uma notícia!");
            return;
        }
        if (txtTitulo.getText().isEmpty() || txtResumo.getText().isEmpty() || txtTexto.getText().isEmpty() || cmbCategoria.getValue() == null|| cmbSituacao.getValue() == null) {
            lblMensagem.setText("Preencha todos os campos!");
            return;
        }

        noticia.setTitulo(txtTitulo.getText());
        noticia.setResumo(txtResumo.getText());
        noticia.setTexto(txtTexto.getText());
        noticia.setCategoria_id(cmbCategoria.getValue());
        noticia.setSituacao(cmbSituacao.getValue());
        noticia.setDestaque(chkDestaque.isSelected());

        //Caso for escolhido para trocar a capa da imagem
        if (imagemSelecionada != null) {
            try {
                Path pastaImagens = Paths.get("src/main/resources/imagens");
                Files.createDirectories(pastaImagens);

                Path destino = pastaImagens.resolve(imagemSelecionada.getName());

                Files.copy(imagemSelecionada.toPath(),destino,StandardCopyOption.REPLACE_EXISTING);

                noticia.setNome_capa_imagem(imagemSelecionada.getName());
            } catch (Exception e) {
                lblMensagem.setText("Erro ao salvar imagem!");
                e.printStackTrace();
                return;
            }
        }
        try {
            NoticiaDAO dao = new NoticiaDAO();
            if (dao.atualizar(noticia)) {
                new LogHistoricoDAO().registrar(Sessao.getUsuarioLogado().getId(), "EDITAR", "NOTICIA", "Editou a notícia: " + txtTitulo.getText());

                lblMensagem.setText("Notícia atualizada com sucesso!");

            }else {
                lblMensagem.setText("Erro ao atualizar notícia!");
            }
        } catch (Exception e) {
            lblMensagem.setText("Erro ao atualizar notícia!");
            e.printStackTrace();
        }
    }
    @FXML
    private void onSelecionarImagem() {

        FileChooser fileChooser = new FileChooser();

        fileChooser.setTitle("Selecionar imagem");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Imagens", "*.png", "*.jpg", "*.jpeg"));

        File arquivo = fileChooser.showOpenDialog(btnSelecionarImagem.getScene().getWindow());
        if (arquivo != null) {
            imagemSelecionada = arquivo;
            lblImagem.setText(arquivo.getName());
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