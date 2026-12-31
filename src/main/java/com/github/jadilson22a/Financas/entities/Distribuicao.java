package com.github.jadilson22a.Financas.entities;

import java.math.BigDecimal;

public interface Distribuicao {
	
	TipoDistribuicao tipo();
	
	BigDecimal necessitiesSaldo(BigDecimal valor);
	BigDecimal lifeStyleSaldo(BigDecimal valor);
	BigDecimal futureSaldo(BigDecimal valor);

}
