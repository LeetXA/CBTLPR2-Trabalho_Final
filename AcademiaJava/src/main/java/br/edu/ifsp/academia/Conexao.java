package br.edu.ifsp.academia;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexao {
    private static final String URL = "jdbc:sqlite:database/academia.db";
    private Conexao() { }

    public static Connection conectar() throws SQLException {
        try {
            Files.createDirectories(Path.of("database"));
        } catch (Exception e) {
            throw new SQLException("Não foi possível criar a pasta database.", e);
        }
        Connection conexao = DriverManager.getConnection(URL);
        criarTabela(conexao);
        return conexao;
    }

    private static void criarTabela(Connection conexao) throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS alunos (" +
            "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
            "nome TEXT NOT NULL, idade INTEGER NOT NULL, peso REAL NOT NULL, " +
            "altura REAL NOT NULL, objetivo TEXT NOT NULL)";
        try (Statement statement = conexao.createStatement()) {
            statement.execute(sql);
        }
    }
}