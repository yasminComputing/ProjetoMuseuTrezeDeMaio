package com.example.projetomuseutrezedemaio.repository;

import com.example.projetomuseutrezedemaio.model.LogHistoricoModel;
import com.example.projetomuseutrezedemaio.model.UsuarioModel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class LogHistoricoDAO {
    /**
     * Método para listar os registros realizados pelos usuários como CRIAR,EDITAR,ARQUIVAR,ATIVAR,DESATIVAR
     * @return retornar a lista do histórico
     */
    public List<LogHistoricoModel> listarHistorico()  {
        try {
            List<LogHistoricoModel> historicos = new ArrayList<>();
            String sql = "SELECT H.*, U.id AS usuario_id, U.nome " +
                    "FROM LOG_HISTORICO H " +
                    "JOIN USUARIO U ON H.usuario_id = U.id " +
                    "ORDER BY H.data_hora DESC";

            Connection con = ConexaoBanco.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                LogHistoricoModel historico = new LogHistoricoModel();
                historico.setId(rs.getInt("id"));

                UsuarioModel usuario = new UsuarioModel();
                usuario.setId(rs.getInt("usuario_id"));
                usuario.setNome(rs.getString("nome"));

                historico.setUsuario_id(usuario);

                historico.setAcao(rs.getString("acao"));
                historico.setEntidade(rs.getString("entidade"));

                int entidadeId = rs.getInt("entidade_id");

                if (rs.wasNull()) {
                    historico.setEntidade_id(null);
                } else {
                    historico.setEntidade_id(entidadeId);
                }
                historico.setDescricao(rs.getString("descricao"));

                historico.setData_hora(rs.getTimestamp("data_hora").toLocalDateTime());

                historicos.add(historico);
            }
            rs.close();
            stmt.close();
            con.close();

            return historicos;
        }catch (Exception e){
            System.out.println("Erro ao listar histórico!");
            e.printStackTrace();

        }
        return null;
    }

    /**
     * Método para registrar no tabela LOG_HISTORICO.
     * @param usuarioId registra o id do usuário que realizou a ação
     * @param acao o tipo de ação realizada
     * @param entidade qual foi a entidade que foi realizada a ação (Usuário, Categoria ou Noticia)
     * @param descricao o motivo da realização dessa ação
     */
    public void registrar(int usuarioId, String acao, String entidade, String descricao) {
        String sql = "INSERT INTO LOG_HISTORICO (usuario_id, acao, entidade, descricao, data_hora) "
                + "VALUES (?, ?, ?, ?, NOW())";
        try (Connection con = ConexaoBanco.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, usuarioId);
            stmt.setString(2, acao);
            stmt.setString(3, entidade);
            stmt.setString(4, descricao);

            stmt.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
