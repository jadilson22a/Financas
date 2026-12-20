package com.github.jadilson22a.Financas.model;

import java.math.BigDecimal;
import java.time.LocalDate;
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

	public DividaFixa(String nome, Integer diaVencimento) {
		this.nome = nome;
		
		if (diaVencimento >= 32 || diaVencimento <= 0) {
			throw new RuntimeException("Insira um dia válido!");
		}
		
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
	
}
