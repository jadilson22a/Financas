package com.github.jadilson22a.Financas.entities;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DividaSaidaDTO(
		Integer id, 
		String nome, 
		BigDecimal valor, 
		LocalDate vencimento, 
		boolean pago) {

}
