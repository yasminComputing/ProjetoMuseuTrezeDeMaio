package com.example.projetomuseutrezedemaio.repository;

import com.example.projetomuseutrezedemaio.model.CategoriaModel;
import com.example.projetomuseutrezedemaio.model.NoticiasModel;
import com.example.projetomuseutrezedemaio.model.Situacao;
import com.example.projetomuseutrezedemaio.model.UsuarioModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NoticiaDAO {
    /**
     * Método para cadastrar as noticias.
     * @param noticia
     * @return retorna verdadeiro quando foi possível realizar o cadastro e falso para não foi registrado
     */
    public boolean cadastrar(NoticiasModel noticia){
        try{
            String sql = "INSERT INTO NOTICIAS (titulo,resumo,texto,nome_capa_imagem,autor,usuario_id,categoria_id,data_publicacao,situacao,destaque) VALUES " +
                        "(?,?,?,?,?,?,?,?,?,?);";
            Connection con = ConexaoBanco.getConnection();

            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, noticia.getTitulo());
            stmt.setString(2, noticia.getResumo());
            stmt.setString(3, noticia.getTexto());
            stmt.setString(4, noticia.getNome_capa_imagem());
            stmt.setString(5, noticia.getAutor());
            stmt.setInt(6, noticia.getUsuario_id().getId());
            stmt.setInt(7, noticia.getCategoria_id().getId());
            stmt.setTimestamp(8, Timestamp.valueOf(noticia.getData_publicacao()));
            stmt.setString(9, noticia.getSituacao().name());
            stmt.setBoolean(10, noticia.isDestaque());

            stmt.executeUpdate();

            stmt.close();
            con.close();

            return true;
        }catch(SQLException ex){
            System.out.println("Erro ao cadastrar noticia!");
            ex.printStackTrace();
            return false;
        }

    }

    /**
     * Editar as noticias
     * @param noticia
     * @return retorna verdadeiro quando foi possível realizar a edição e falso para não foi realizado a edição
     */
    public boolean atualizar(NoticiasModel noticia) {
        try {
            String sql = "UPDATE NOTICIAS SET titulo = ?, resumo = ?, texto = ?, " +
                    "categoria_id = ?, situacao = ?, destaque = ? WHERE id = ?";

            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, noticia.getTitulo());
            stmt.setString(2, noticia.getResumo());
            stmt.setString(3, noticia.getTexto());
            stmt.setInt(4, noticia.getCategoria_id().getId());
            stmt.setString(5, noticia.getSituacao().name());
            stmt.setBoolean(6, noticia.isDestaque());
            stmt.setInt(7, noticia.getId());

            stmt.executeUpdate();

            stmt.close();
            con.close();

            return true;

        } catch (SQLException ex) {
            System.out.println("Erro ao atualizar notícia!");
            ex.printStackTrace();
            return false;
        }
    }

    /**
     * Método para listar as noticias por usuário
     * @param usuarioId pega o identificador do usuário
     * @return retorna a lista de noticias
     */
    public List<NoticiasModel> listarPorUsuario(int usuarioId){
        try {
            List<NoticiasModel> noticias = new ArrayList<>();

            String sql = "SELECT n.*, c.nome_categoria " +
                    "FROM NOTICIAS n " +
                    "LEFT JOIN CATEGORIA c ON n.categoria_id = c.id " +
                    "WHERE n.usuario_id = ?";

            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setInt(1, usuarioId);

            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                NoticiasModel noticia = new NoticiasModel();

                noticia.setId(rs.getInt("id"));
                noticia.setTitulo(rs.getString("titulo"));
                noticia.setResumo(rs.getString("resumo"));
                noticia.setTexto(rs.getString("texto"));
                noticia.setNome_capa_imagem(rs.getString("nome_capa_imagem"));
                noticia.setAutor(rs.getString("autor"));


                CategoriaModel categoria = new CategoriaModel();
                categoria.setId(rs.getInt("categoria_id"));
                categoria.setNome(rs.getString("nome_categoria"));

                noticia.setCategoria_id(categoria);

                String situacao = rs.getString("situacao");

                if (situacao != null) {
                    noticia.setSituacao(Situacao.valueOf(situacao));
                }

                noticia.setDestaque(rs.getBoolean("destaque"));

                UsuarioModel usuario = new UsuarioModel();
                usuario.setId(rs.getInt("usuario_id"));

                noticia.setUsuario_id(usuario);

                Timestamp data = rs.getTimestamp("data_publicacao");
                if (data != null) {
                    noticia.setData_publicacao(data.toLocalDateTime());
                }
                noticias.add(noticia);
            }
            rs.close();
            stmt.close();
            con.close();
            return noticias;
        }catch(SQLException e){
            System.out.println("Erro ao listar noticias por usuário");
            e.printStackTrace();
            return null;
        }
    }
    public List<NoticiasModel> listarPublicadas(){
        try {
            List<NoticiasModel> noticias = new ArrayList<>();

            String sql = "SELECT n.*, c.nome_categoria " +
                    "FROM NOTICIAS n " +
                    "LEFT JOIN CATEGORIA c ON n.categoria_id = c.id " +
                    "WHERE n.situacao = ? " +
                    "ORDER BY n.data_publicacao DESC";

            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, Situacao.PUBLICADA.name());

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                NoticiasModel noticia = new NoticiasModel();

                noticia.setId(rs.getInt("id"));
                noticia.setTitulo(rs.getString("titulo"));
                noticia.setResumo(rs.getString("resumo"));
                noticia.setTexto(rs.getString("texto"));
                noticia.setNome_capa_imagem(rs.getString("nome_capa_imagem"));
                noticia.setAutor(rs.getString("autor"));

                CategoriaModel categoria = new CategoriaModel();
                categoria.setId(rs.getInt("categoria_id"));
                categoria.setNome(rs.getString("nome_categoria"));

                noticia.setCategoria_id(categoria);

                Timestamp data = rs.getTimestamp("data_publicacao");
                if (data != null) {
                    noticia.setData_publicacao(data.toLocalDateTime());
                }
                noticia.setSituacao(Situacao.valueOf(rs.getString("situacao")));
                noticia.setDestaque(rs.getBoolean("destaque"));
                noticias.add(noticia);
            }
            rs.close();
            stmt.close();
            con.close();
            return noticias;
        }catch(SQLException  e){
            System.out.println("Erro ao listar noticias publicadas!");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Método para verificar se existe alguma noticia cadastrada no sistema, caso não vai ser cadastradas 2 noticias exemplo no sistema
     * @return
     */
    public boolean verificarNoticiaCadastrada() {

        String sql = "SELECT COUNT(*) FROM NOTICIAS";

        try (Connection conn = ConexaoBanco.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.out.println("Erro ao verificar notícias cadastradas!");
            e.printStackTrace();
        }

        return false;
    }


}
