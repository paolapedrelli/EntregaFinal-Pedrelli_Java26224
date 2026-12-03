package com.preentrega.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.preentrega.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Integer> {
}
