package com.github.jadilson22a.Financas.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.jadilson22a.Financas.entities.DividaFixaEntradaDTO;
import com.github.jadilson22a.Financas.entities.DividaFixaSaidaDTO;
import com.github.jadilson22a.Financas.services.DividaFixaService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/fixa")
public class DividaFixaController {

	private DividaFixaService service;

	public DividaFixaController(DividaFixaService service) {
		this.service = service;
	}
	
	@PostMapping("/criar")
	public ResponseEntity<DividaFixaSaidaDTO> criar(
			@RequestBody DividaFixaEntradaDTO dto){
		return new ResponseEntity<DividaFixaSaidaDTO>(
				service.salvar(dto.toDividaFixa()).toDto(), 
				HttpStatus.CREATED);
	}
	
	@PutMapping("/atualizar/{id}")
	public ResponseEntity<DividaFixaSaidaDTO> atualizar(
			@PathVariable(value = "id") Integer id, @RequestBody DividaFixaEntradaDTO dto){
		return new ResponseEntity<DividaFixaSaidaDTO>(service.atualizar(
				id, dto.toDividaFixa()).toDto(), HttpStatus.OK);
	}
	
	@GetMapping("/buscar/tudo")
	public ResponseEntity<List<DividaFixaSaidaDTO>> buscarTudo(){
		return new ResponseEntity<List<DividaFixaSaidaDTO>>(
				service.buscarTudo().stream().map(x -> x.toDto()).toList(),
				HttpStatus.OK);
	}
	
	@GetMapping("/buscar/id")
	public ResponseEntity<DividaFixaSaidaDTO> buscarId(
			@PathParam(value = "id") Integer id){
		return new ResponseEntity<DividaFixaSaidaDTO>(
				service.buscarId(id).toDto(),
				HttpStatus.OK);
	}
	
	@DeleteMapping("/excluir/{id}")
	public ResponseEntity<DividaFixaSaidaDTO> excluir(
			@PathVariable(value = "id") Integer id){
		service.excluir(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	@GetMapping("/buscar/nome")
	public ResponseEntity<List<DividaFixaSaidaDTO>> buscarNome(
			@PathParam(value ="nome") String nome){
		return new ResponseEntity<>(
				service.buscarNome(nome).stream().map(x -> x.toDto()).toList(), 
				HttpStatus.OK);
	}
}
