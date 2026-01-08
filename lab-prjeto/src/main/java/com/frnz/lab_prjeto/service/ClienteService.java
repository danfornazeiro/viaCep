package com.frnz.lab_prjeto.service;

import com.frnz.lab_prjeto.model.Cliente;
import com.frnz.lab_prjeto.model.Endereco;

public interface ClienteService {

    Iterable<Cliente> buscarTodos();

    Cliente buscarPorId(Long id);

    void inserir(Cliente cliente);

    void atualizar(Long id, Cliente cliente);

    void deletar(Long id);

}
