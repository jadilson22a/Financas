package com.github.jadilson22a.Financas.controllers;

import java.math.BigDecimal;
import java.util.List;
import java.util.jar.Attributes.Name;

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

import com.github.jadilson22a.Financas.entities.DividaEntradaDTO;
import com.github.jadilson22a.Financas.entities.DividaSaidaDTO;
import com.github.jadilson22a.Financas.services.DividaService;

import jakarta.websocket.server.PathParam;

@RestController
@RequestMapping("/divida")
public class DividaController {
	
	private DividaService service;

	public DividaController(DividaService service) {
		this.service = service;
	}
	
	@PostMapping("/criar")
	public ResponseEntity<DividaSaidaDTO > criar(
			@RequestBody DividaEntradaDTO dto) {
		return new ResponseEntity<DividaSaidaDTO>(
				service.salvar(dto.toDivida()).toDto(), 
				HttpStatus.CREATED);
	}
	
	@PutMapping("/atualizar/{id}")
	public ResponseEntity<DividaSaidaDTO> atualizar(
			@PathVariable(name = "id") Integer id, 
			@RequestBody DividaEntradaDTO dto) {
		return new ResponseEntity<DividaSaidaDTO>(
				service.atualizar(id, dto.toDivida()).toDto(), 
				HttpStatus.ACCEPTED);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<DividaSaidaDTO> excluir(
			@PathVariable(name = "id") Integer id) {
		service.excluir(id);
		return new ResponseEntity<>(HttpStatus.OK);
	} 
	
	@GetMapping("/buscar/id")
	public ResponseEntity<DividaSaidaDTO> buscarId(
			@PathParam(value = "id") Integer id) {
		return new ResponseEntity<DividaSaidaDTO>(
				service.buscarId(id).toDto(), 
				HttpStatus.OK);
	}
	
	@GetMapping("/buscar/nome")
	public ResponseEntity<List<DividaSaidaDTO>> buscarNome(
			@PathParam(value = "nome") String nome) {
		return new ResponseEntity<List<DividaSaidaDTO>>(
				service.buscar(nome).stream().map(x -> x.toDto()).toList(), 
				HttpStatus.OK);
	}
	
	@GetMapping("/buscar/pago")
	public ResponseEntity<List<DividaSaidaDTO>> buscarPago(
			@PathParam(value = "pago") boolean pago) {
		return new ResponseEntity<List<DividaSaidaDTO>>(
				service.buscar(pago).stream().map(x -> x.toDto()).toList(), 
				HttpStatus.OK);
	}
	
	@PostMapping("/pagar/{id}")
	public ResponseEntity<DividaSaidaDTO> pagar(
			@PathVariable Integer id, 
			@PathParam(value = "valor") BigDecimal valor) {
		return new ResponseEntity<DividaSaidaDTO>(
				service.pagar(id, valor).toDto(), 
				HttpStatus.ACCEPTED);
	}
	
	@GetMapping("/buscar/tudo")
	public ResponseEntity<List<DividaSaidaDTO>> buscarTudo() {
		return new ResponseEntity<List<DividaSaidaDTO>>(
				service.buscarTudo().stream().map(x -> x.toDto()).toList(), 
				HttpStatus.OK);
	}
}
