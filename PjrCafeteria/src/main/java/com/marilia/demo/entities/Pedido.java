package com.marilia.demo.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

//aqui é onde voce modela as entidades,no caso o pedido com atributos e get e sets
@Entity
@Table(name = "tb_pedido") //nome da table
public class Pedido {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)//to falando que o id vai ser gerado automaticamente
	private Long id;
	@NotNull
	private String descricao;
	@NotNull
	private double valorTotal;
	private LocalDate datapedido;
	
	
	@ManyToOne
	@JoinColumn(name = "cliente_id") //aqui é um relacionamento, a chave estrangeira esta aqui
	private Cliente cliente;
 
	public Pedido() {
		
	}

	public Pedido(Long id, @NotNull String descricao, @NotNull double valorTotal, LocalDate datapedido,
			Cliente cliente) {
		this.id = id;
		this.descricao = descricao;
		this.valorTotal = valorTotal;
		this.datapedido = datapedido;
		this.cliente = cliente;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public double getValorTotal() {
		return valorTotal;
	}

	public void setValorTotal(double valorTotal) {
		this.valorTotal = valorTotal;
	}

	public LocalDate getDatapedido() {
		return datapedido;
	}

	public void setDatapedido(LocalDate datapedido) {
		this.datapedido = datapedido;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	
	
}
