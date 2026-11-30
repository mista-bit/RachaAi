package com.rachaai.dao;

import com.rachaai.model.Pessoa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class PessoaDAOTest {
    private Connection connection;
    private PreparedStatement statement;
    private ResultSet results;
    private PessoaDAO dao;

    @BeforeEach
    void setUp() {
        connection = mock(Connection.class);
        statement = mock(PreparedStatement.class);
        results = mock(ResultSet.class);
        dao = new PessoaDAO(connection);
    }

    @Test
    void createsPessoaAndStoresGeneratedId() throws Exception {
        Pessoa pessoa = new Pessoa(0, "Alice");
        ResultSet keys = mock(ResultSet.class);
        when(connection.prepareStatement(anyString(), eq(Statement.RETURN_GENERATED_KEYS))).thenReturn(statement);
        when(statement.getGeneratedKeys()).thenReturn(keys);
        when(keys.next()).thenReturn(true);
        when(keys.getInt(1)).thenReturn(7);

        assertEquals(7, dao.inserir(pessoa));
        assertEquals(7, pessoa.getId());
        verify(statement).setString(1, "Alice");
    }

    @Test
    void readsPessoaById() throws Exception {
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(results);
        when(results.next()).thenReturn(true);
        when(results.getInt("id")).thenReturn(7);
        when(results.getString("nome")).thenReturn("Alice");

        Optional<Pessoa> pessoa = dao.buscarPorId(7);

        assertTrue(pessoa.isPresent());
        assertEquals("Alice", pessoa.get().getNome());
        verify(statement).setInt(1, 7);
    }

    @Test
    void listsPessoas() throws Exception {
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(results);
        when(results.next()).thenReturn(true, false);
        when(results.getInt("id")).thenReturn(7);
        when(results.getString("nome")).thenReturn("Alice");

        List<Pessoa> pessoas = dao.listar();

        assertEquals(1, pessoas.size());
        assertEquals("Alice", pessoas.get(0).getNome());
    }

    @Test
    void updatesAndDeletesPessoa() throws Exception {
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeUpdate()).thenReturn(1);

        assertTrue(dao.atualizar(new Pessoa(7, "Alice")));
        assertTrue(dao.excluir(7));
    }
}
