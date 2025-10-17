package com.senai.apicadastro.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.apicadastro.entities.Cliente;
import com.senai.apicadastro.services.ClienteService;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

	@Autowired
	private ClienteService service;
	
	@PostMapping
	public Cliente cadastrar(@RequestBody Cliente cliente) {
		return service.salvar(cliente);
	}
	
	@GetMapping
	public List<Cliente> listar(){
		return service.listarTodos();
	}
	
	@GetMapping("/{id}")
	public Cliente buscarPorID(@PathVariable Long id) {
		return service.buscarPorID(id);
	}
	
	@PutMapping("/{id}")
	public Cliente atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
		return service.atualizar(id, cliente);
	}
	
	@DeleteMapping("/{id}")
	public String deletar( Long id) {
		return service.deletar(id);
	}
	
}
