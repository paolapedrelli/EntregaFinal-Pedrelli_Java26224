package com.preentrega.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.preentrega.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

}