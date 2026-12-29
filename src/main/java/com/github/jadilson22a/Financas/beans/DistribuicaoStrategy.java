package com.github.jadilson22a.Financas.beans;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.github.jadilson22a.Financas.entities.Distribuicao;
import com.github.jadilson22a.Financas.entities.TipoDistribuicao;


// classe responsável por verificar no sistema as estratégias de distribuicao
/**
 *  Funcionamento: toda estrategia de distribuicao deve estar anotada com @Component e
 *  deve implementar Distribuicao.
 *  
 *  Está classe busca essa distribuicao automaticamente pelo spring container e 
 *  a transforma em um MAP com seu tipo como key.
 *  
 *  Essa key(tipo distribuição) acha a distribuicao
 *  
 *  Problema resolvido: usuario so informa o tipo de estrategia no JSON e a API
 *   se responsabiliza em achar essa estrategia de distribuicao
 */
@Component
public class DistribuicaoStrategy {
	
	private final Map<TipoDistribuicao, Distribuicao> estrategias;

	public DistribuicaoStrategy(List<Distribuicao> estrategias) {
		this.estrategias = estrategias.stream()
				.collect(Collectors.toMap(Distribuicao::tipo, x -> x));
	}
	
	public Distribuicao atribuir(TipoDistribuicao tipoDistribuicao) {
		Distribuicao distribuicao = estrategias.get(tipoDistribuicao);
		
		if (distribuicao == null) {
			throw new RuntimeException("Distribuicao não encontrada!");
		}
		
		return distribuicao;
	}

}
