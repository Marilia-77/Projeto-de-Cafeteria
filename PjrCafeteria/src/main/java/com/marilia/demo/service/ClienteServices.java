package com.marilia.demo.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.marilia.demo.dtos.ClienteRequestDTO;
import com.marilia.demo.dtos.ClienteResponseDTO;
import com.marilia.demo.entities.Cliente;
import com.marilia.demo.repositories.ClienteRepository;
import com.marilia.demo.repositories.PedidoRepository;

@Service //aqui é a regra de negocios de clientes
public class ClienteServices {

    private final ClienteRepository clienteRepository;
    private final PedidoRepository pedidoRepository;

    @Autowired
    public ClienteServices(ClienteRepository clienteRepository, PedidoRepository pedidoRepository) {
        this.clienteRepository = clienteRepository;
        this.pedidoRepository = pedidoRepository;
    }
//metodo para salvar os clientes
    public ClienteResponseDTO salvar(ClienteRequestDTO DTO) {
        if(DTO.getEmail() == null || !DTO.getEmail().contains("@")) {
            throw new RuntimeException("Email de cliente inválido");
        }
        Cliente cliente = new Cliente();
        cliente.setNome(DTO.getNome());
        cliente.setEmail(DTO.getEmail());
        
        Cliente salvo = clienteRepository.save(cliente);
        
       
        return new ClienteResponseDTO(
                salvo.getId(), 
                salvo.getNome(),
                salvo.getEmail()
        );
    }
    //metodo para listar os clientes

    public List<ClienteResponseDTO> listar(){
        return clienteRepository.findAll().stream().map(cliente -> new ClienteResponseDTO(
                cliente.getId(), // CORREÇÃO: Adicionado cliente.getId()
                cliente.getNome(),
                cliente.getEmail()
        )).collect(Collectors.toList());
    }
//metodo para achar clientes por nome
    public ClienteResponseDTO getClienteByNome(String nome) {
        Cliente cliente = clienteRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Nome do cliente é inválido"));
        
 
        return new ClienteResponseDTO(
                cliente.getId(), 
                cliente.getNome(),
                cliente.getEmail()
        );
    }
//esse é pra deletar os clientes
    @Transactional 
    public void deletar(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado.");
        }
        pedidoRepository.deleteByClienteId(id); 
        clienteRepository.deleteById(id);
    }
}
