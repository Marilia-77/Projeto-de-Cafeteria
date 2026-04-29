package com.marilia.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.marilia.demo.dtos.PedidoRequestDTO;
import com.marilia.demo.dtos.PedidoResponseDTO;
import com.marilia.demo.service.PedidoServices;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name="Pedidos", description = "API rest de gerenciamento dos pedidos")
@RestController
@RequestMapping("/pedidos") 
@CrossOrigin("*") 
public class PedidoController {
	
	private final PedidoServices service;

	public PedidoController(PedidoServices service) {
		this.service = service;
	}
	@PostMapping 
	@Operation(summary = "Cadastra novos pedidos")
	public PedidoResponseDTO salvar(@RequestBody PedidoRequestDTO DTO) {
		return service.salvar(DTO);
	}
	@GetMapping("/listanome")
	@Operation(summary="Lista os pedidos pelo nome dos clientes")
	public List<PedidoResponseDTO> getPedidoByName(@RequestParam String nome){
		return service.getPedidoByName(nome);
	}
	
	
	

}
