package com.marilia.demo.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marilia.demo.dtos.ClienteRequestDTO;
import com.marilia.demo.dtos.ClienteResponseDTO;
import com.marilia.demo.service.ClienteServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
@Tag(name="Cliente", description = "API rest de gerenciamento dos clientes")
@RestController
@RequestMapping("/clientes")
@CrossOrigin("*")
public class ClienteController {

    private final ClienteServices service;
    
    public ClienteController(ClienteServices service) {
        this.service = service;
    }
    
    @PostMapping
	@Operation(summary = "Cadastra novos clientes")
    public ClienteResponseDTO salvar(@RequestBody ClienteRequestDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping
	@Operation(summary="Lista os clientes")
    public List<ClienteResponseDTO> listar(){
        return service.listar();
    }

    @GetMapping("/nome/{nome}")
	@Operation(summary="Lista os clientes pelo nome dos clientes")
    public ClienteResponseDTO buscarPorNome(@PathVariable String nome) {
        return service.getClienteByNome(nome);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}