package com.senai.apicadastro.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.apicadastro.entities.Cliente;
import com.senai.apicadastro.repositories.ClienteRepository;

@Service
public class ClienteService {

	@Autowired
	private ClienteRepository repository;
	
	public List<Cliente> listarTodos(){
		return repository.findAll();
	}
	
	public Cliente buscarPorID(Long id) {
		Cliente cliente = repository.findById(id).orElse(null);
		return cliente;
	}
	
	public Cliente salvar(Cliente cliente) {
		return repository.save(cliente);
	}

	public Cliente atualizar(Long id, Cliente cNovo) {
		// Recebe as informações com base na ID
		//Armazena no objeto cliente
		Cliente cVelho = repository.findById(id).get();
		
		//Atribuindo o valor de NOME do novo objeto
		//para o nome do antigo objeto
		//alterando o valor armazenado no Banco
		cVelho.setNomeCliente(cNovo.getNomeCliente());
		cVelho.setCpf(cNovo.getCpf());
		cVelho.setEmail(cNovo.getEmail());
		
		return repository.save(cVelho);
	}
	
	public String deletar(Long id) {
		Cliente cliente = buscarPorID(id);
		
		repository.delete(cliente);
		
		return "Cliente com a ID" + id + "foi excluido.";
	}
	
}
