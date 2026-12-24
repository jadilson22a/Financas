package com.github.jadilson22a.Financas.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.github.jadilson22a.Financas.entities.DividaFixaSaidaDTO;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class DividaFixa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "nome")
	private String nome;
	
	@Column(name = "valor_previsto", precision = 10, scale = 2)
	private BigDecimal valorPrevisto;
	
	@Column(name = "dia_vencimento")
	private Integer diaVencimento;

	public DividaFixa() {
	}

	public DividaFixa(String nome, Integer diaVencimento, BigDecimal valorPrevisto) {
		this.nome = nome;
		
		if (diaVencimento >= 32 || diaVencimento <= 0) {
			throw new RuntimeException("Insira um dia válido!");
		}
		
		this.diaVencimento = diaVencimento;
		this.valorPrevisto = valorPrevisto;
	}
	
	public DividaFixa(
			Integer id, 
			String nome, 
			BigDecimal valorPrevisto, 
			Integer diaVencimento) {
		if (diaVencimento >= 32 || diaVencimento <= 0) {
			throw new RuntimeException("Insira um dia válido!");
		}
		
		this.id = id;
		this.nome = nome;
		this.valorPrevisto = valorPrevisto;
		this.diaVencimento = diaVencimento;
	}

	public Divida toDivida() {
		return new Divida(
				nome, 
				valorPrevisto, 
				LocalDate.of(
						LocalDate.now().getYear(), 
						LocalDate.now().getMonth(), 
						this.diaVencimento));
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

	public BigDecimal getValorPrevisto() {
		return valorPrevisto;
	}

	public void setValorPrevisto(BigDecimal valorPrevisto) {
		this.valorPrevisto = valorPrevisto;
	}

	public Integer getDiaVencimento() {
		return diaVencimento;
	}

	public void setDiaVencimento(Integer diaVencimento) {
		this.diaVencimento = diaVencimento;
	}
	
	public DividaFixaSaidaDTO toDto() {
		return new DividaFixaSaidaDTO(id, nome, valorPrevisto, diaVencimento);
	}
	
}
