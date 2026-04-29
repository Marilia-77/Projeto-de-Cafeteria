package com.marilia.demo.dtos;

import java.time.LocalDate;

import com.marilia.demo.entities.Cliente;
//aqui ele pede o que o pedido precisa ter
public class PedidoRequestDTO {
	private String descricao;
	private double valorTotal;
	private LocalDate datapedido;
	private Cliente cliente;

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