package com.marilia.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.marilia.demo.dtos.PedidoRequestDTO;
import com.marilia.demo.dtos.PedidoResponseDTO;
import com.marilia.demo.entities.Cliente;
import com.marilia.demo.entities.Pedido;
import com.marilia.demo.repositories.ClienteRepository;
import com.marilia.demo.repositories.PedidoRepository;

@Service
public class PedidoServices {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository; 

    @Autowired
    public PedidoServices(PedidoRepository pedidoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }
//metodo para salvar pedidos 
    public PedidoResponseDTO salvar(PedidoRequestDTO DTO) {
        // validacao pra ver se ele existe(nao sei se realmete precisa, mas eu fiz isso pra nao ter chance de erro mesmo)
        Cliente clienteExistente = clienteRepository.findById(DTO.getCliente().getId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado com ID: " + DTO.getCliente().getId()));

        Pedido pedido = new Pedido();
        pedido.setDescricao(DTO.getDescricao());
        pedido.setDatapedido(DTO.getDatapedido());
        pedido.setValorTotal(DTO.getValorTotal());
        pedido.setCliente(clienteExistente);

        Pedido salvo = pedidoRepository.save(pedido);

        return new PedidoResponseDTO(
                salvo.getDescricao(),
                salvo.getDatapedido(),
                salvo.getValorTotal(),
                salvo.getCliente().getNome(),
                salvo.getCliente().getEmail()
        );
    }
//lista pedidos pelo nome
    public List<PedidoResponseDTO> getPedidoByName(String nome) {
        List<Pedido> pedidos = pedidoRepository.buscarPorNomeCliente(nome);

        if (pedidos.isEmpty()) {
            throw new RuntimeException("Nenhum pedido encontrado para o cliente: " + nome);
        }

        return pedidos.stream()
                .map(pedido -> new PedidoResponseDTO(
                        pedido.getDescricao(),
                        pedido.getDatapedido(),
                        pedido.getValorTotal(),
                        pedido.getCliente().getNome(),
                        pedido.getCliente().getEmail()
                ))
                .toList();
    }
}