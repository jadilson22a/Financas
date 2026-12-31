package com.github.jadilson22a.Financas.beans;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.github.jadilson22a.Financas.entities.Distribuicao;
import com.github.jadilson22a.Financas.entities.TipoDistribuicao;

@Component
public class DistribuicaoPadrao implements Distribuicao {

	private Double percentualNecessities = 50.0;
	private Double percentualLifeStyle = 30.0;
	private Double percentualFuture = 20.0;

	@Override
	public TipoDistribuicao tipo() {
		return TipoDistribuicao.padrao;
	}

	@Override
	public BigDecimal necessitiesSaldo(BigDecimal valor) {
		return BigDecimal.valueOf(valor.doubleValue()*(percentualNecessities/100));
	}

	@Override
	public BigDecimal lifeStyleSaldo(BigDecimal valor) {
		return BigDecimal.valueOf(valor.doubleValue()*(percentualLifeStyle/100));
	}

	@Override
	public BigDecimal futureSaldo(BigDecimal valor) {
		return BigDecimal.valueOf(valor.doubleValue()*(percentualFuture/100));
	}

}
