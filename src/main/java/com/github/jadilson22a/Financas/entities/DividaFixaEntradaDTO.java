package com.github.jadilson22a.Financas.entities;

import java.math.BigDecimal;

import com.github.jadilson22a.Financas.model.DividaFixa;

public record DividaFixaEntradaDTO(
		String nome, 
		Integer diaVencimento, 
		BigDecimal valorPrevisto) {

	public DividaFixa toDividaFixa(){
		return new DividaFixa(nome, diaVencimento, valorPrevisto);
	}
}
