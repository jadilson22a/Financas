package com.github.jadilson22a.Financas.entities;

import java.math.BigDecimal;

public interface Distribuicao {
	
	TipoDistribuicao tipo();
	
	Double necessitiesSaldo(BigDecimal valor);
	Double lifeStyleSaldo(BigDecimal valor);
	Double futureSaldo(BigDecimal valor);

}
