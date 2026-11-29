package com.rachaai.dao;

import com.rachaai.model.Fatura;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class FaturaDAO {
    private final Connection connection;

    public FaturaDAO(Connection connection) {
        this.connection = Objects.requireNonNull(connection);
    }

    public int inserir(Fatura fatura) throws SQLException {
        String sql = "INSERT INTO faturas (nome, vencimento, criacao) VALUES (?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, fatura.getNome());
            statement.setDate(2, Date.valueOf(fatura.getVencimento()));
            statement.setDate(3, Date.valueOf(fatura.getCriacao()));
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("A inserção não retornou um identificador");
                }
                int id = keys.getInt(1);
                fatura.setId(id);
                return id;
            }
        }
    }

    public Optional<Fatura> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, nome, vencimento, criacao FROM faturas WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet results = statement.executeQuery()) {
                return results.next()
                        ? Optional.of(mapear(results))
                        : Optional.empty();
            }
        }
    }

    public List<Fatura> listar() throws SQLException {
        String sql = "SELECT id, nome, vencimento, criacao FROM faturas";
        List<Fatura> faturas = new ArrayList<>();
        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                faturas.add(mapear(results));
            }
        }
        return faturas;
    }

    public boolean atualizar(Fatura fatura) throws SQLException {
        String sql = "UPDATE faturas SET nome = ?, vencimento = ?, criacao = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fatura.getNome());
            statement.setDate(2, Date.valueOf(fatura.getVencimento()));
            statement.setDate(3, Date.valueOf(fatura.getCriacao()));
            statement.setInt(4, fatura.getId());
            return statement.executeUpdate() > 0;
        }
    }

    public boolean excluir(int id) throws SQLException {
        String sql = "DELETE FROM faturas WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            return statement.executeUpdate() > 0;
        }
    }

    private Fatura mapear(ResultSet results) throws SQLException {
        return new Fatura(results.getInt("id"), results.getString("nome"),
                results.getDate("vencimento").toLocalDate(), results.getDate("criacao").toLocalDate());
    }
}
