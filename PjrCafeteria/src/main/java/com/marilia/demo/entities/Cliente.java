package com.marilia.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;

@Entity//aqui é a modelagem dos clientes
@Table(name = "tb_cliente")//o nome da tabela no sql
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)//gera o id automaticamente
	private Long id;
	
	@NotNull//aqui é a validacao
	private String nome;
	@Email
	private String email;
	


	
	public Cliente() {
		
	}

	public Cliente(Long id, @NotNull String nome, @Email String email) {
		this.id = id;
		this.nome = nome;
		this.email = email;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	
}

