package com.rachaai.service;

import com.rachaai.model.Pessoa;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DivisorDespesas {
    public Map<Pessoa, BigDecimal> dividir(BigDecimal valor, List<Pessoa> participantes, Pessoa pagador) {
        Objects.requireNonNull(valor, "valor não pode ser nulo");
        Objects.requireNonNull(participantes, "participantes não podem ser nulos");
        Objects.requireNonNull(pagador, "pagador não pode ser nulo");

        if (participantes.isEmpty() || participantes.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("É necessário informar participantes válidos");
        }
        if (participantes.stream().distinct().count() != participantes.size()) {
            throw new IllegalArgumentException("Participantes não podem se repetir");
        }
        if (!participantes.contains(pagador)) {
            throw new IllegalArgumentException("O pagador deve estar entre os participantes");
        }

        BigDecimal valorEmCentavos = valor.setScale(2, RoundingMode.HALF_UP);
        if (valorEmCentavos.signum() <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo");
        }

        BigDecimal parcelaBase = valorEmCentavos.divide(
                BigDecimal.valueOf(participantes.size()), 2, RoundingMode.DOWN);
        BigDecimal restante = valorEmCentavos.subtract(
                parcelaBase.multiply(BigDecimal.valueOf(participantes.size())));
        Map<Pessoa, BigDecimal> divisao = new LinkedHashMap<>();
        for (Pessoa participante : participantes) {
            divisao.put(participante, parcelaBase);
        }
        divisao.put(pagador, divisao.get(pagador).add(restante));

        return Collections.unmodifiableMap(divisao);
    }
}
