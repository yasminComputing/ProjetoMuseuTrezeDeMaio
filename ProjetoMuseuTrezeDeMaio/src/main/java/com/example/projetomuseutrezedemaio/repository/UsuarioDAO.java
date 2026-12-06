
package com.example.projetomuseutrezedemaio.repository;

import com.example.projetomuseutrezedemaio.model.UsuarioModel;
import com.example.projetomuseutrezedemaio.model.Perfil;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {
    /**
     * Método que busca localizar o usuário através do email
     * @param email usuado como parâmetro para verificar
     * @return retorna o usuário
     */
    public UsuarioModel buscarPorEmail(String email) {
        try {
            String sql = "SELECT * FROM USUARIO WHERE email = ?";
            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            UsuarioModel usuario = null;

            if (rs.next()) {
                usuario = new UsuarioModel();

                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setPerfil(Perfil.valueOf(rs.getString("perfil_acesso")));
                usuario.setAtivo(rs.getString("ativo").equals("Ativo"));
            }

            rs.close();
            stmt.close();
            con.close();

            return usuario;
        }catch (SQLException e){
            System.out.println("Erro ao buscar usuário por email!");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Método para validar o acesso do usuário no sistema.
     * @param email
     * @param senha
     * @return retorna o usuário
     */
    public UsuarioModel fazerLogin(String email, String senha){
        try {
            UsuarioModel usuario = buscarPorEmail(email);
            if (usuario == null) {
                return null;
            }
            boolean senhaCorreta = BCrypt.checkpw(senha, usuario.getSenha());

            if (usuario.isAtivo() && senhaCorreta) {
                return usuario;
            }
        }catch (Exception e){
            System.out.println("Erro ao fazer login");
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Método que tem como objetivo listar os usuários cadastrados no sistema.
     * @return
     */
    public List<UsuarioModel> listarUsuarios() {
        List<UsuarioModel> usuarios = new ArrayList<>();
        try {
            String sql = "SELECT * FROM USUARIO;";
            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                UsuarioModel usuario = new UsuarioModel();
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setPerfil(Perfil.valueOf(rs.getString("perfil_acesso")));
                usuario.setAtivo(rs.getString("ativo").equals("Ativo"));

                usuarios.add(usuario);
            }
            rs.close();
            stmt.close();
            con.close();
            return usuarios;
        } catch (SQLException e) {
            System.out.println("Erro ao listar usuários!");
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Método que busca alterar o status do usuário para ativo ou desativo
     * @param id identificador do usuário
     * @param ativo
     */
    public void alterarStatus(int id, boolean ativo) {
        try {
            String sql = "UPDATE USUARIO SET ativo = ? WHERE id = ?";
            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, ativo ? "Ativo" : "Desativo");
            stmt.setInt(2, id);

            stmt.executeUpdate();

            stmt.close();
            con.close();
        }catch (SQLException e ){
            System.out.println("Ocorreu erro ao alterar o status do usuário!");
            e.printStackTrace();
        }
    }

    /**
     * Método para cadastrar os usuários no sistema
     * @param usuario
     */
    public void cadastrar(UsuarioModel usuario){
        try {
            String sql = "INSERT INTO USUARIO(nome,email,senha,perfil_acesso,ativo) VALUES (?,?,?,?,?)";
            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());

            String senhaHash = BCrypt.hashpw(usuario.getSenha(), BCrypt.gensalt());
            stmt.setString(3, senhaHash);

            stmt.setString(4, usuario.getPerfil_Acesso().name());
            stmt.setString(5, "Ativo");

            stmt.executeUpdate();

            stmt.close();
            con.close();
        }catch (SQLException e){
            System.out.println("Erro ao cadastrar usuário");
            e.printStackTrace();
        }
    }

    /**
     * Método para atualizar os dados do usuário como nome e email
     * @param usuario
     */
    public void atualizarPerfil(UsuarioModel usuario){
        try {
            String sql = "UPDATE USUARIO SET nome = ?, email = ? WHERE id = ?";
            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setInt(3, usuario.getId());
            stmt.executeUpdate();

            stmt.close();
            con.close();
        }catch (SQLException e){
            System.out.println("Erro ao atualizar usuário!");
            e.printStackTrace();
        }
    }

    /**
     * Método para atualizar a senha do usuário.
     * @param id identificador do usuário
     * @param senha senha em texto plano que será criptografada
     */
    public void atualizarSenha(int id, String senha){
        try {
            String sql = "UPDATE USUARIO SET senha = ? WHERE id = ?";

            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);

            String senhaHash = BCrypt.hashpw(senha, BCrypt.gensalt());

            stmt.setString(1, senhaHash);
            stmt.setInt(2, id);

            stmt.executeUpdate();

            stmt.close();
            con.close();
        }catch (SQLException e){
            System.out.println("Ocorreu erro ao tentar atualizar a senha!");
            e.printStackTrace();
        }
    }
}
