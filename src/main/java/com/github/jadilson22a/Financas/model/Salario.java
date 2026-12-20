package com.github.jadilson22a.Financas.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.github.jadilson22a.Financas.entities.TipoRecebimento;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Salario {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "valor", precision = 10, scale = 2)
	private BigDecimal valor;
	
	@Column(name = "data_recebimento")
	private LocalDate dataRecebimento;
	
	@Column(name = "tipo_recebimento")
	@Enumerated(EnumType.STRING)
	private TipoRecebimento tipoRecebimento;
	
	@Column(name = "descricao")
	private String descricao;

	public Salario() {
	}

	public Salario(
			Integer id, 
			BigDecimal valor, 
			LocalDate dataRecebimento, 
			TipoRecebimento tipoRecebimento,
			String descricao) {
		this.id = id;
		this.valor = valor;
		this.dataRecebimento = dataRecebimento;
		this.tipoRecebimento = tipoRecebimento;
		this.descricao = descricao;
	}

	public Salario(
			BigDecimal valor, 
			LocalDate dataRecebimento, 
			TipoRecebimento tipoRecebimento, 
			String descricao) {
		this.valor = valor;
		this.dataRecebimento = dataRecebimento;
		this.tipoRecebimento = tipoRecebimento;
		this.descricao = descricao;
	}
	
	
	
}
