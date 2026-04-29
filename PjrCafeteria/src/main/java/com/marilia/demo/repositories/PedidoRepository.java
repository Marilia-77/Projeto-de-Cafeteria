package com.marilia.demo.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.marilia.demo.entities.Pedido;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    @Query("SELECT p FROM Pedido p JOIN p.cliente c WHERE c.nome LIKE %:nome%") 
    List<Pedido> buscarPorNomeCliente(@Param("nome") String nome);

    void deleteByClienteId(Long clienteId);
}