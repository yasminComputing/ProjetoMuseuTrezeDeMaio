
package com.example.projetomuseutrezedemaio.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConexaoBanco {

    public static Connection getConnection() throws SQLException {

        Properties propriedades = new Properties();

        try (InputStream arquivo = ConexaoBanco.class
                .getClassLoader()
                .getResourceAsStream("database.properties")) {

            if (arquivo == null) {
                throw new SQLException("Arquivo database.properties não encontrado!");
            }

            propriedades.load(arquivo);

            String url = propriedades.getProperty("db.url");
            String usuario = propriedades.getProperty("db.user");
            String senha = propriedades.getProperty("db.password");

            return DriverManager.getConnection(url, usuario, senha);

        } catch (IOException e) {
            throw new SQLException("Erro ao carregar as configurações do banco de dados.", e);
        }
    }
}
