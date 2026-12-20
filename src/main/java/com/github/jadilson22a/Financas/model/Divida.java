package com.github.jadilson22a.Financas.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.github.jadilson22a.Financas.entities.DividaSaidaDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Divida {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "nome")
	private String nome;
	
	@Column(name = "valor", precision = 10, scale = 2)
	private BigDecimal valor;
	
	@Column(name = "vencimento")
	private LocalDate vencimento;
	
	@Column(name = "pago")
	private boolean pago = false;
	
	public Divida(
			Integer id, 
			String nome, 
			BigDecimal valor, 
			LocalDate vencimento, 
			boolean pago) {
		this.id = id;
		this.nome = nome;
		this.valor = valor;
		this.vencimento = vencimento;
		this.pago = pago;
	}
	
	

	public Divida(String nome, BigDecimal valor, LocalDate vencimento) {
		this.nome = nome;
		this.valor = valor;
		this.vencimento = vencimento;
	}


	public Divida() {
	}
	
	public void pagar(BigDecimal valor) {
		if(valor.equals(this.valor)) {
			this.pago = true;
		}else if(valor.compareTo(this.valor) == 1){
			throw new RuntimeException("Valor acima da divida!");
		}else {
			this.valor = this.valor.subtract(valor);
		}
	}



	public Integer getId() {
		return id;
	}



	public void setId(Integer id) {
		this.id = id;
	}



	public String getNome() {
		return nome;
	}



	public void setNome(String nome) {
		this.nome = nome;
	}



	public BigDecimal getValor() {
		return valor;
	}



	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}



	public LocalDate getVencimento() {
		return vencimento;
	}



	public void setVencimento(LocalDate vencimento) {
		this.vencimento = vencimento;
	}



	public boolean isPago() {
		return pago;
	}
	
	

	public DividaSaidaDTO toDto() {
		return new DividaSaidaDTO(id, nome, valor, vencimento, pago);
	}
}
