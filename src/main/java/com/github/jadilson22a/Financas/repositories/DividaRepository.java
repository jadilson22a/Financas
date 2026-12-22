package com.github.jadilson22a.Financas.repositories;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.jadilson22a.Financas.model.Divida;

public interface DividaRepository extends JpaRepository<Divida, Integer> {
	
	List<Divida> findByNome(String nome);
	List<Divida> findByPago(boolean isPago);
	Optional<Divida> findByVencimentoAndNome(LocalDate dataVencimento, String nome);

}
