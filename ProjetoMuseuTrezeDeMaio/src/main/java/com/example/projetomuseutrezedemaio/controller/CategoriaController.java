package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.CategoriaModel;
import com.example.projetomuseutrezedemaio.repository.CategoriaDAO;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class CategoriaController {

    @FXML private TextField txtNomeCategoria;
    @FXML private TextArea txtDescricao;
    @FXML private Label lblMensagem;

    @FXML private TableView<CategoriaModel> tabelaCategorias;
    @FXML private TableColumn<CategoriaModel, Integer> colId;
    @FXML private TableColumn<CategoriaModel, String> colNome;
    @FXML private TableColumn<CategoriaModel, String> colDescricao;

    private CategoriaModel categoriaSelecionada;

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colDescricao.setCellValueFactory(new PropertyValueFactory<>("descricao"));

        carregarCategorias();
    }

    private void carregarCategorias() {
        try {
            CategoriaDAO dao = new CategoriaDAO();

            tabelaCategorias.getItems().clear();
            tabelaCategorias.getItems().addAll(dao.listar());

        } catch (Exception e) {
            e.printStackTrace();
            lblMensagem.setText("Erro ao carregar categorias já cadastradas.");
        }
    }

    @FXML
    private void onSalvar() {

        String nome = txtNomeCategoria.getText().trim();
        String descricao = txtDescricao.getText().trim();

        if (nome.isEmpty()) {
            lblMensagem.setText("Informe o nome da categoria.");
            return;
        }

        try {
            CategoriaDAO dao = new CategoriaDAO();
            if (categoriaSelecionada == null) {
                CategoriaModel categoria = new CategoriaModel(nome,descricao);
                dao.cadastrar(categoria);

                lblMensagem.setText("Categoria cadastrada!");

            }else {
                categoriaSelecionada.setNome(nome);
                categoriaSelecionada.setDescricao(descricao);

                dao.atualizar(categoriaSelecionada);

                lblMensagem.setText("Categoria atualizada!");
            }
            onLimpar();
            carregarCategorias();
        } catch (Exception e) {
            e.printStackTrace();
            lblMensagem.setText("Erro ao salvar!");
        }
    }

    @FXML
    private void onEditar() {
        categoriaSelecionada = tabelaCategorias.getSelectionModel().getSelectedItem();

        if (categoriaSelecionada == null) {
            lblMensagem.setText("Selecione uma categoria na tabela.");
            return;
        }
        txtNomeCategoria.setText(categoriaSelecionada.getNome());
        txtDescricao.setText(categoriaSelecionada.getDescricao());

    }
    @FXML
    private void onExcluir() {
        CategoriaModel categoria = tabelaCategorias.getSelectionModel().getSelectedItem();

        if (categoria == null) {
            lblMensagem.setText("Selecione uma categoria para exclusão.");
            return;
        }
        try {
            CategoriaDAO dao = new CategoriaDAO();
            dao.excluir(categoria.getId());

            lblMensagem.setText("Categoria excluída !");

            onLimpar();
            carregarCategorias();
        } catch (Exception e) {
            e.printStackTrace();
            lblMensagem.setText("Erro ao tentar excluir categoria");
        }
    }
    @FXML
    private void onLimpar() {
        txtNomeCategoria.clear();
        txtDescricao.clear();
        categoriaSelecionada = null;
    }
    @FXML
    private void voltar() {
        Stage stage = (Stage) lblMensagem.getScene().getWindow();
        stage.close();
    }
}