package br.edu.ifsp.academia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AlunoDAO {
    public void inserir(Aluno aluno) throws SQLException {
        String sql = "INSERT INTO alunos (nome, idade, peso, altura, objetivo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexao = Conexao.conectar();
             PreparedStatement comando = conexao.prepareStatement(sql)) {
            comando.setString(1, aluno.getNome());
            comando.setInt(2, aluno.getIdade());
            comando.setFloat(3, aluno.getPeso());
            comando.setFloat(4, aluno.getAltura());
            comando.setString(5, aluno.getObjetivo());
            comando.executeUpdate();
        }
    }
}