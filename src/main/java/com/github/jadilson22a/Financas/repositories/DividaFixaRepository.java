package com.github.jadilson22a.Financas.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.jadilson22a.Financas.model.DividaFixa;

public interface DividaFixaRepository extends JpaRepository<DividaFixa, Integer> {

	List<DividaFixa> findByNome(String nome);

}
