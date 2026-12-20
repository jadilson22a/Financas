package com.github.jadilson22a.Financas.entities;

import java.util.List;

public interface Crud<T, ID> {

	T salvar(T objeto);
	T atualizar(ID id,T objeto);
	void excluir(ID id);
	T buscarId(ID id);
	List<T> buscarTudo();
	
}
