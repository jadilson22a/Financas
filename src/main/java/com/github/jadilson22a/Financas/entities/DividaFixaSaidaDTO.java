package com.github.jadilson22a.Financas.entities;

import java.math.BigDecimal;

public record DividaFixaSaidaDTO(
		Integer id, 
		String nome, 
		BigDecimal valorPrevisto, 
		Integer diaVencimento) {

}
