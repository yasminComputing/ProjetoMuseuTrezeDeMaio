package com.example.projetomuseutrezedemaio.controller;

import com.example.projetomuseutrezedemaio.model.Perfil;
import com.example.projetomuseutrezedemaio.model.Sessao;
import com.example.projetomuseutrezedemaio.model.UsuarioModel;
import com.example.projetomuseutrezedemaio.repository.LogHistoricoDAO;
import com.example.projetomuseutrezedemaio.repository.UsuarioDAO;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class GerenciarUsuariosController {
    @FXML private ListView<UsuarioModel> listaUsuarios;
    @FXML private Label lblMensagem;
    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private ComboBox<Perfil> cmbPerfil;

    private UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    public void initialize(){
        carregarUsuarios();
        cmbPerfil.getItems().setAll(Perfil.EDITOR,Perfil.LEITOR);
    }

    private void carregarUsuarios(){
        listaUsuarios.getItems().setAll(usuarioDAO.listarUsuarios());
    }

    @FXML
    private void onCadastrar() {
        String nome = txtNome.getText();
        String email = txtEmail.getText();
        String senha = txtSenha.getText();
        Perfil perfil = cmbPerfil.getValue();

        if (nome.isEmpty() || email.isEmpty() || senha.isEmpty() || perfil == null) {
            lblMensagem.setText("Preencha todos os campos!");
            return;
        }
        try {
            if (usuarioDAO.buscarPorEmail(email) != null) {
                lblMensagem.setText("Já existe este email cadastrado!");
                return;
            }
            UsuarioModel usuario = new UsuarioModel();

            usuario.setNome(nome);
            usuario.setEmail(email);
            usuario.setSenha(senha);
            usuario.setPerfil(perfil);
            usuario.setAtivo(true);

            usuarioDAO.cadastrar(usuario);
            new LogHistoricoDAO().registrar(Sessao.getUsuarioLogado().getId(), "CRIAR", "USUARIO", "Cadastrou o usuário: " + usuario.getNome());

            lblMensagem.setText("Usuário cadastrado com sucesso!");

            txtNome.clear();
            txtEmail.clear();
            txtSenha.clear();
            cmbPerfil.setValue(null);

            carregarUsuarios();
        } catch (Exception e) {
            lblMensagem.setText("Erro ao cadastrar usuário!");
            e.printStackTrace();
        }
    }
    @FXML
    private void onAtivar(){
        UsuarioModel usuario = listaUsuarios.getSelectionModel().getSelectedItem();
        if(usuario == null){
            lblMensagem.setText("Escolha um usuário");
            return;
        }
        try{
            usuarioDAO.alterarStatus(usuario.getId(), true);
            new LogHistoricoDAO().registrar(Sessao.getUsuarioLogado().getId(), "ATIVAR", "USUARIO", "Usário ativado: " + usuario.getNome());

            lblMensagem.setText("Status Ativo!");
            carregarUsuarios();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    public void onDesativar() {
        UsuarioModel usuario = listaUsuarios.getSelectionModel().getSelectedItem();
        if (usuario == null) {
            lblMensagem.setText("Escolha um usuário");
            return;
        }
        try {
            usuarioDAO.alterarStatus(usuario.getId(), false);

            new LogHistoricoDAO().registrar(Sessao.getUsuarioLogado().getId(), "DESATIVAR", "USUARIO", "Usuário desativado: " + usuario.getNome());

            lblMensagem.setText("Status Desativado!");
            carregarUsuarios();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
