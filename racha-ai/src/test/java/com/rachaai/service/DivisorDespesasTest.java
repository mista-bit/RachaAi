package com.rachaai.service;

import com.rachaai.model.Pessoa;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class DivisorDespesasTest {
    private final DivisorDespesas divisor = new DivisorDespesas();

    @Test
    void distributesRemainderToPayer() {
        Pessoa alice = new Pessoa(1, "Alice");
        Pessoa bruno = new Pessoa(2, "Bruno");
        Pessoa carla = new Pessoa(3, "Carla");

        Map<Pessoa, BigDecimal> resultado = divisor.dividir(
                new BigDecimal("100.00"), List.of(alice, bruno, carla), bruno);

        assertEquals(new BigDecimal("33.33"), resultado.get(alice));
        assertEquals(new BigDecimal("33.34"), resultado.get(bruno));
        assertEquals(new BigDecimal("33.33"), resultado.get(carla));
        assertEquals(new BigDecimal("100.00"),
                resultado.values().stream().reduce(BigDecimal.ZERO, BigDecimal::add));
    }

    @Test
    void dividesExactAmountsAndSingleParticipant() {
        Pessoa alice = new Pessoa(1, "Alice");
        Pessoa bruno = new Pessoa(2, "Bruno");

        assertEquals(List.of(new BigDecimal("30.00"), new BigDecimal("30.00"), new BigDecimal("30.00")),
                divisor.dividir(new BigDecimal("90"), List.of(alice, bruno, new Pessoa(3, "Carla")), alice)
                        .values().stream().toList());
        assertEquals(new BigDecimal("12.34"),
                divisor.dividir(new BigDecimal("12.34"), List.of(alice), alice).get(alice));
    }

    @Test
    void roundsInputToCurrencyPrecisionBeforeDividing() {
        Pessoa alice = new Pessoa(1, "Alice");
        Pessoa bruno = new Pessoa(2, "Bruno");

        Map<Pessoa, BigDecimal> resultado = divisor.dividir(
                new BigDecimal("10.005"), List.of(alice, bruno), alice);

        assertEquals(new BigDecimal("5.01"), resultado.get(alice));
        assertEquals(new BigDecimal("5.00"), resultado.get(bruno));
    }

    @Test
    void rejectsInvalidParticipantsAndAmounts() {
        Pessoa alice = new Pessoa(1, "Alice");
        Pessoa bruno = new Pessoa(2, "Bruno");

        assertThrows(IllegalArgumentException.class,
                () -> divisor.dividir(BigDecimal.ONE, List.of(), alice));
        assertThrows(IllegalArgumentException.class,
                () -> divisor.dividir(BigDecimal.ONE, List.of(alice), bruno));
        assertThrows(IllegalArgumentException.class,
                () -> divisor.dividir(BigDecimal.ZERO, List.of(alice), alice));
        assertThrows(IllegalArgumentException.class,
                () -> divisor.dividir(BigDecimal.ONE, List.of(alice, alice), alice));
    }
}
