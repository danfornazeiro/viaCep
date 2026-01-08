package com.frnz.lab_prjeto.service.impl;

import com.frnz.lab_prjeto.model.Cliente;
import com.frnz.lab_prjeto.model.Endereco;
import com.frnz.lab_prjeto.model.EnderecoRepository;
import com.frnz.lab_prjeto.service.ClienteService;
import com.frnz.lab_prjeto.service.ViaCepService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.frnz.lab_prjeto.model.ClienteRepository;

import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository repository;
    @Autowired
    private EnderecoRepository enderecoRepository;
    @Autowired
    private ViaCepService serviceCep;

    @Override
    public Iterable<Cliente> buscarTodos() {
       return repository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        Optional<Cliente> cliente = repository.findById(id);
        return cliente.get();
    }

    @Override
    public void inserir(Cliente cliente) {
        salvarClienteComCep(cliente);
    }



    @Override
    public void atualizar(Long id, Cliente cliente) {
        Optional<Cliente> clienteBd = repository.findById(id);
        if(clienteBd.isPresent()){
            salvarClienteComCep(cliente);
        }
    }

    @Override
    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private void salvarClienteComCep(Cliente cliente) {
        String cep = cliente.getEndereco().getCep();
        Endereco endereco = enderecoRepository.findById(Long.valueOf(cep)).orElseGet(() -> {
            Endereco Novoendereco = serviceCep.consultarCep(cep);
            enderecoRepository.save(Novoendereco);
            return Novoendereco;
        });
        cliente.setEndereco(endereco);
        repository.save(cliente);
    }
}
