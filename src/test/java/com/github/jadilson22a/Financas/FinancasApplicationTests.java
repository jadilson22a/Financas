package com.github.jadilson22a.Financas;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.github.jadilson22a.Financas.model.DividaFixa;
import com.github.jadilson22a.Financas.services.DividaFixaService;

@SpringBootTest
class FinancasApplicationTests {
	
	@Autowired
	private DividaFixaService service;

	@Test
	void contextLoads() {
		service.salvar(new DividaFixa("Netflix", 19, BigDecimal.valueOf(50.5)));
	}

}
