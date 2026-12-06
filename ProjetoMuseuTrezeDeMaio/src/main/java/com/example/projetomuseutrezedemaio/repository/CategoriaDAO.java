package com.example.projetomuseutrezedemaio.repository;

import com.example.projetomuseutrezedemaio.model.CategoriaModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {
    /**
     * Metodo para cadastro de Categorias passando como parâmetro a classe CategoriaModel que segue o modelo declaro no MySQL
     * @param categoria
     * @throws Exception
     */
    public void cadastrar(CategoriaModel categoria) {
          try {
                String sql = "INSERT INTO CATEGORIA (nome_categoria, descricao) VALUES (?, ?)";

                Connection con = ConexaoBanco.getConnection();
                PreparedStatement stmt = con.prepareStatement(sql);

                stmt.setString(1, categoria.getNome());
                stmt.setString(2, categoria.getDescricao());

                stmt.executeUpdate();

                stmt.close();
                con.close();
          }catch(Exception e){
                System.out.println("Erro ao cadastrar categoria!");
                e.printStackTrace();
          }
    }

    /**
     * Método para listar as categorias cadastradas
     * @return retorna as categorias registradas
     */
    public List<CategoriaModel> listar(){
        try {
            List<CategoriaModel> categorias = new ArrayList<>();

            String sql = "SELECT * FROM CATEGORIA";

            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                CategoriaModel categoria = new CategoriaModel();
                categoria.setId(rs.getInt("id"));
                categoria.setNome(rs.getString("nome_categoria"));
                categoria.setDescricao(rs.getString("descricao"));

                categorias.add(categoria);
            }
            rs.close();
            stmt.close();
            con.close();

            return categorias;
        }catch(Exception e){
            System.out.println("Erro ao listar as categorias cadastradas!");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Método para editar  nome e descrição da categoria já cadastrada.
     * @param categoria
     */
    public void atualizar(CategoriaModel categoria){
        try {
            String sql = "UPDATE CATEGORIA SET nome_categoria = ?, descricao = ? WHERE id = ?";

            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, categoria.getNome());
            stmt.setString(2, categoria.getDescricao());
            stmt.setInt(3, categoria.getId());

            stmt.executeUpdate();

            stmt.close();
            con.close();
        }catch(Exception e){
            System.out.println("Erro ao atualizar categoria!");
            e.printStackTrace();
        }
    }

    /**
     * Método para exclusão de categorias cadastradas
     * @param id usado como parâmetro para exclusão de categoria
     */
    public void excluir(int id){
        try {
            String sql = "DELETE FROM CATEGORIA WHERE id = ?";
            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setInt(1, id);

            stmt.executeUpdate();

            stmt.close();
            con.close();
        }catch(Exception e){
            System.out.println("Ocorreu erro ao tentar excluir categoria!");
            e.printStackTrace();
        }
    }
}