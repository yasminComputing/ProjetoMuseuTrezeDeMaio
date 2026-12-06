package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.*;
import com.example.projetomuseutrezedemaio.repository.*;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.io.File;
import java.time.LocalDateTime;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class NoticiaController {

    @FXML private TextField txtTitulo;
    @FXML private TextArea txtResumo;
    @FXML private TextArea txtTexto;

    @FXML private ComboBox<CategoriaModel> cmbCategoria;
    @FXML private ComboBox<Situacao> cmbSituacao;

    @FXML private Button btnSelecionarImagem;
    @FXML private Label lblImagem;
    @FXML private Label lblMensagem;

    @FXML private CheckBox chkDestaque;

    private File imagemSelecionada;

    private NoticiaDAO noticiaDAO = new NoticiaDAO();
    private CategoriaDAO categoriaDAO = new CategoriaDAO();

    @FXML
    public void initialize() {
        cmbSituacao.getItems().setAll(Situacao.values());
        cmbSituacao.setValue(Situacao.RASCUNHO);
        carregarCategorias();
    }
    private void carregarCategorias() {
        try {
            cmbCategoria.getItems().setAll(categoriaDAO.listar());
        } catch (Exception e) {
            lblMensagem.setText("Erro ao carregar categorias!");
            e.printStackTrace();
        }
    }

    @FXML
    private void onSelecionarImagem() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Selecionar imagem de capa");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Imagens", "*.jpg", "*.jpeg", "*.png"));
        Stage stage = (Stage) btnSelecionarImagem.getScene().getWindow();

        imagemSelecionada = fileChooser.showOpenDialog(stage);
        if (imagemSelecionada != null) {
            lblImagem.setText(imagemSelecionada.getName());
        }
    }

    @FXML
    private void onSalvar() {
        if (txtTitulo.getText().isEmpty() || txtResumo.getText().isEmpty() || txtTexto.getText().isEmpty() || cmbCategoria.getValue() == null || cmbSituacao.getValue() == null) {
            lblMensagem.setText("Preencha todos os campos obrigatórios!");
            return;
        }

        UsuarioModel usuario = Sessao.getUsuarioLogado();

        NoticiasModel noticia = new NoticiasModel();

        noticia.setTitulo(txtTitulo.getText());
        noticia.setResumo(txtResumo.getText());
        noticia.setTexto(txtTexto.getText());

        noticia.setCategoria_id(cmbCategoria.getValue());
        noticia.setSituacao(cmbSituacao.getValue());

        noticia.setDestaque(chkDestaque.isSelected());

        noticia.setUsuario_id(usuario);
        noticia.setAutor(usuario.getNome());

        noticia.setData_publicacao(LocalDateTime.now());

        // Salvar imagem na pasta imagens
        if (imagemSelecionada != null) {
            try {
                Path pastaImagens = Paths.get("src/main/resources/imagens");

                // Criar pasta caso não exista
                Files.createDirectories(pastaImagens);

                // Caminho de salvamento
                Path destino = pastaImagens.resolve(imagemSelecionada.getName());

                // Copiar imagem
                Files.copy(imagemSelecionada.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);

                noticia.setNome_capa_imagem(imagemSelecionada.getName());
            } catch (Exception e) {
                lblMensagem.setText("Erro ao salvar imagem!");
                e.printStackTrace();
                return;
            }
        }
        if (noticiaDAO.cadastrar(noticia)) {

            new LogHistoricoDAO().registrar(usuario.getId(), "CRIAR", "NOTICIA", "Cadastrou a notícia: " + txtTitulo.getText());
            lblMensagem.setText("Notícia cadastrada com sucesso!");
            limparCampos();
        } else {
            lblMensagem.setText("Erro ao cadastrar notícia!");
        }
    }

    private void limparCampos() {
        txtTitulo.clear();
        txtResumo.clear();
        txtTexto.clear();

        cmbCategoria.setValue(null);
        cmbSituacao.setValue(Situacao.RASCUNHO);

        chkDestaque.setSelected(false);

        imagemSelecionada = null;
        lblImagem.setText("Nenhuma imagem selecionada");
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
