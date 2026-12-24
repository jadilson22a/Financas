package com.github.jadilson22a.Financas.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.github.jadilson22a.Financas.entities.Crud;
import com.github.jadilson22a.Financas.model.Divida;
import com.github.jadilson22a.Financas.model.DividaFixa;
import com.github.jadilson22a.Financas.repositories.DividaFixaRepository;

import jakarta.annotation.PostConstruct;

@Service
public class DividaFixaService implements Crud<DividaFixa, Integer>{
	
	private DividaFixaRepository repository;
	private DividaService dividaService;

	public DividaFixaService(DividaFixaRepository repository, DividaService dividaService) {
		this.repository = repository;
		this.dividaService = dividaService;
	}

	@Override
	public DividaFixa salvar(DividaFixa dividaFixa) {
		return repository.save(dividaFixa);
	}

	@Override
	public DividaFixa atualizar(Integer id, DividaFixa dividaFixa) {
		dividaFixa.setId(id);
		return repository.save(dividaFixa);
	}

	@Override
	public void excluir(Integer id) {
		repository.deleteById(id);
	}

	@Override
	public DividaFixa buscarId(Integer id) {
		return repository.findById(id).orElseThrow();
	}

	@Override
	public List<DividaFixa> buscarTudo() {
		return repository.findAll();
	}
	
	private void criarDivida(DividaFixa dividaFixa) {
		Divida divida = dividaFixa.toDivida();
		
		if(dividaService.buscar(divida.getVencimento(), divida.getNome()) == null) {
			dividaService.salvar(divida);
		}
	}
	
	@PostConstruct
	private void AtualizarDividas() {
		List<DividaFixa> dividasFixas = buscarTudo();
		
		for(DividaFixa x: dividasFixas) {
			criarDivida(x);
		}
	}
	
	public List<DividaFixa> buscarNome(String nome){
		return repository.findByNome(nome);
	}

}
