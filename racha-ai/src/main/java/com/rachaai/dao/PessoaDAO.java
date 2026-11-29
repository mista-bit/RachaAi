package com.rachaai.dao;

import com.rachaai.model.Pessoa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class PessoaDAO {
    private final Connection connection;

    public PessoaDAO(Connection connection) {
        this.connection = Objects.requireNonNull(connection);
    }

    public int inserir(Pessoa pessoa) throws SQLException {
        String sql = "INSERT INTO pessoas (nome) VALUES (?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, pessoa.getNome());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("A inserção não retornou um identificador");
                }
                int id = keys.getInt(1);
                pessoa.setId(id);
                return id;
            }
        }
    }

    public Optional<Pessoa> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome FROM pessoas WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet results = statement.executeQuery()) {
                return results.next()
                        ? Optional.of(new Pessoa(results.getInt("id"), results.getString("nome")))
                        : Optional.empty();
            }
        }
    }

    public List<Pessoa> listar() throws SQLException {
        String sql = "SELECT id, nome FROM pessoas";
        List<Pessoa> pessoas = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                pessoas.add(new Pessoa(results.getInt("id"), results.getString("nome")));
            }
        }
        return pessoas;
    }

    public boolean atualizar(Pessoa pessoa) throws SQLException {
        String sql = "UPDATE pessoas SET nome = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, pessoa.getNome());
            statement.setInt(2, pessoa.getId());
            return statement.executeUpdate() > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM pessoas WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }
}
