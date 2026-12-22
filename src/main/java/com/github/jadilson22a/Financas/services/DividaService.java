package com.github.jadilson22a.Financas.services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.github.jadilson22a.Financas.entities.Crud;
import com.github.jadilson22a.Financas.model.Divida;
import com.github.jadilson22a.Financas.repositories.DividaRepository;

@Service
public class DividaService implements Crud<Divida, Integer> {

	private DividaRepository repository;
	
	public DividaService(DividaRepository repository) {
			this.repository = repository;
	}

	@Override
	public Divida salvar(Divida divida) {
		return repository.save(divida);
	}

	@Override
	public Divida atualizar(Integer id, Divida divida) {
		divida.setId(id);
		return repository.save(divida);
	}

	@Override
	public void excluir(Integer id) {
		repository.deleteById(id);
	}

	@Override
	public Divida buscarId(Integer id) {
		return repository.findById(id).orElseThrow();
	}
	
	public List<Divida> buscar(String nome) {
		return repository.findByNome(nome);
	}
	
	public List<Divida> buscar(boolean isPago) {
		return repository.findByPago(isPago);
	}
	
	public Divida pagar(Integer id, BigDecimal valor) {
		Divida divida = buscarId(id);
		divida.pagar(valor);
		return repository.save(divida);
	}

	@Override
	public List<Divida> buscarTudo() {
		return repository.findAll();
	}
	
	public Divida buscar(LocalDate dataVencimento, String nome) {
		return repository.findByVencimentoAndNome(dataVencimento, nome).orElse(null);
	}

}
