package com.example.projetomuseutrezedemaio;

import com.example.projetomuseutrezedemaio.model.*;
import com.example.projetomuseutrezedemaio.repository.LogHistoricoDAO;
import com.example.projetomuseutrezedemaio.repository.NoticiaDAO;
import com.example.projetomuseutrezedemaio.repository.UsuarioDAO;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.time.LocalDateTime;


public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        criarAdministrador();
        criarNoticiaExemplos();
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/view/Login.fxml"));

        Scene scene = new Scene(fxmlLoader.load(), 500, 400);

        stage.setTitle("Museu Treze de Maio");
        stage.setScene(scene);
        stage.show();

    }

    /**
     * Método para criar o administrador no sistema. Quando não tiver nenhum usuário no sistema, este método irá criar o administrador que
     * atráves dele será possível adicionar mais outros usuários (Leitor,Editor).
     * @throws Exception
     */
    private void criarAdministrador() throws Exception {
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        UsuarioModel existente = usuarioDAO.buscarPorEmail("administrador@museu.com");

        if (existente == null) {
            UsuarioModel admin = new UsuarioModel();
            admin.setNome("Administrador");
            admin.setEmail("administrador@museu.com");
            admin.setSenha("1234567");
            admin.setPerfil(Perfil.ADMINISTRADOR);
            admin.setAtivo(true);
            usuarioDAO.cadastrar(admin);
            UsuarioModel administrador = new UsuarioDAO().buscarPorEmail("administrador@museu.com");
            new LogHistoricoDAO().registrar(administrador.getId(), "CRIAR", "USUARIO", "Cadastrado o administrador no sistema");

        }
    }

    /**
     * Método para criar 2 noticias exemplos vinculando com o administrador
     * @throws Exception
     */
    private void criarNoticiaExemplos() throws Exception{
        NoticiaDAO noticiaDAO = new NoticiaDAO();

        if (noticiaDAO.verificarNoticiaCadastrada()) {
            return;
        }
        UsuarioModel administrador = new UsuarioModel();
        administrador.setId(1);

        NoticiasModel noticia1 = new NoticiasModel();
        noticia1.setTitulo("Museu ganha cartaz novo na entrada");
        noticia1.setResumo("Notícia de exemplo sobre a entrada do museu.");
        noticia1.setTexto("O Museu Treze de Maio colocou um cartaz novo na entrada. Venha conhecer o acervo e as exposições sobre a cultura afro-brasileira em Santa Maria.");
        noticia1.setNome_capa_imagem("capa_noticia.jpg");
        noticia1.setAutor("Equipe do Museu");
        noticia1.setUsuario_id(administrador);

        CategoriaModel categoria1 = new CategoriaModel();
        categoria1.setId(1);
        noticia1.setCategoria_id(categoria1);

        noticia1.setData_publicacao(LocalDateTime.now());
        noticia1.setSituacao(Situacao.PUBLICADA);
        noticia1.setDestaque(true);

        noticiaDAO.cadastrar(noticia1);
        new LogHistoricoDAO().registrar(administrador.getId(), "CRIAR", "NOTICIA", "Cadastrada a notícia: " + noticia1.getTitulo());

        NoticiasModel noticia2 = new NoticiasModel();
        noticia2.setTitulo("Oficina de percussão em breve");
        noticia2.setResumo("Notícia de exemplo sobre uma oficina.");
        noticia2.setTexto("Em breve o museu terá uma oficina de percussão para a comunidade. Os detalhes serão divulgados aqui, então fique de olho no feed.");
        noticia2.setNome_capa_imagem("capa_noticia.jpg");
        noticia2.setAutor("Equipe do Museu");
        noticia2.setUsuario_id(administrador);

        CategoriaModel categoria2 = new CategoriaModel();
        categoria2.setId(2);
        noticia2.setCategoria_id(categoria2);

        noticia2.setData_publicacao(LocalDateTime.now());
        noticia2.setSituacao(Situacao.PUBLICADA);
        noticia2.setDestaque(false);

        noticiaDAO.cadastrar(noticia2);
        new LogHistoricoDAO().registrar(administrador.getId(), "CRIAR", "NOTICIA", "Cadastrada a notícia: " + noticia2.getTitulo());

    }
}