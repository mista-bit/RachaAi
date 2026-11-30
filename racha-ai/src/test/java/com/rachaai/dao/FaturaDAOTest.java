package com.rachaai.dao;

import com.rachaai.model.Fatura;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class FaturaDAOTest {
    private Connection connection;
    private PreparedStatement statement;
    private ResultSet results;
    private FaturaDAO dao;

    @BeforeEach
    void setUp() {
        connection = mock(Connection.class);
        statement = mock(PreparedStatement.class);
        results = mock(ResultSet.class);
        dao = new FaturaDAO(connection);
    }

    @Test
    void createsFaturaAndStoresGeneratedId() throws Exception {
        Fatura fatura = new Fatura(0, "Aluguel",
                LocalDate.of(2026, 12, 10), LocalDate.of(2026, 11, 10));
        ResultSet keys = mock(ResultSet.class);
        when(connection.prepareStatement(anyString(), eq(Statement.RETURN_GENERATED_KEYS))).thenReturn(statement);
        when(statement.getGeneratedKeys()).thenReturn(keys);
        when(keys.next()).thenReturn(true);
        when(keys.getInt(1)).thenReturn(9);

        assertEquals(9, dao.inserir(fatura));
        assertEquals(9, fatura.getId());
        verify(statement).setDate(2, Date.valueOf(LocalDate.of(2026, 12, 10)));
    }

    @Test
    void readsFaturaById() throws Exception {
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(results);
        when(results.next()).thenReturn(true);
        when(results.getInt("id")).thenReturn(9);
        when(results.getString("nome")).thenReturn("Aluguel");
        when(results.getDate("vencimento")).thenReturn(Date.valueOf(LocalDate.of(2026, 12, 10)));
        when(results.getDate("criacao")).thenReturn(Date.valueOf(LocalDate.of(2026, 11, 10)));

        Optional<Fatura> fatura = dao.buscarPorId(9);

        assertTrue(fatura.isPresent());
        assertEquals("Aluguel", fatura.get().getNome());
        assertEquals(LocalDate.of(2026, 12, 10), fatura.get().getVencimento());
        verify(statement).setInt(1, 9);
    }

    @Test
    void listsFaturas() throws Exception {
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeQuery()).thenReturn(results);
        when(results.next()).thenReturn(true, false);
        when(results.getInt("id")).thenReturn(9);
        when(results.getString("nome")).thenReturn("Aluguel");
        when(results.getDate("vencimento")).thenReturn(Date.valueOf(LocalDate.of(2026, 12, 10)));
        when(results.getDate("criacao")).thenReturn(Date.valueOf(LocalDate.of(2026, 11, 10)));

        List<Fatura> faturas = dao.listar();

        assertEquals(1, faturas.size());
        assertEquals("Aluguel", faturas.get(0).getNome());
    }

    @Test
    void updatesAndDeletesFatura() throws Exception {
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        when(statement.executeUpdate()).thenReturn(1);
        Fatura fatura = new Fatura(9, "Aluguel",
                LocalDate.of(2026, 12, 10), LocalDate.of(2026, 11, 10));

        assertTrue(dao.atualizar(fatura));
        assertTrue(dao.excluir(9));
    }
}
