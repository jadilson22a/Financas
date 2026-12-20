	package com.github.jadilson22a.Financas.entities;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.github.jadilson22a.Financas.model.Divida;

public record DividaEntradaDTO(String nome, BigDecimal valor, LocalDate vencimento) {

	public Divida toDivida() {
		return new Divida(nome, valor, vencimento);
	}
}
