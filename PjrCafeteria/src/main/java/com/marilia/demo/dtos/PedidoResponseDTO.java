package com.marilia.demo.dtos;

import java.time.LocalDate;
//aqui eu projeto o que eue pedi no rquest, isso aqui é o que vai aparecer la pro cliente
public class PedidoResponseDTO {

    private String descricao;
    private LocalDate datapedido;
    private double valorTotal;

    private String nomeCliente;
    private String emailCliente;
//o que eu vou mostrar
    public PedidoResponseDTO(
            String descricao,
            LocalDate datapedido,
            double valorTotal,
            String nomeCliente,
            String emailCliente) {

        this.descricao = descricao;
        this.datapedido = datapedido;
        this.valorTotal = valorTotal;
        this.nomeCliente = nomeCliente;
        this.emailCliente = emailCliente;
    }
//os get e setters
    public String getDescricao() {
        return descricao;
    }

    public LocalDate getDatapedido() {
        return datapedido;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getEmailCliente() {
        return emailCliente;
    }
}
