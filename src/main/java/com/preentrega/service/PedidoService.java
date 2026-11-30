package com.preentrega.service;

import java.util.ArrayList;
import java.util.List;

import com.preentrega.exception.StockInsuficienteException;

import com.preentrega.model.DetallePedido;
import com.preentrega.model.Pedido;
import com.preentrega.model.Producto;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service


public class PedidoService {

    private List<Pedido> pedidos = new ArrayList<>();

    private static int contadorId = 1;

    private ProductoService productoService;

    public PedidoService(ProductoService productoService) {
        this.productoService = productoService;
    }

public Pedido crearPedido() {
    Pedido pedido = new Pedido();

    pedido.setId(contadorId);
    contadorId++;

    pedidos.add(pedido);

    return pedido;
}

public Pedido obtenerPorId(int id) {
    for (Pedido pedido : pedidos) {
        if (pedido.getId() == id) {
            return pedido;
        }
    }

    throw new IllegalArgumentException("No se encontró el pedido con id " + id);
}

public void agregarProducto (Pedido pedido, int idProducto, int cantidad) {

    Producto producto = productoService.obtenerPorId(idProducto);

    if (cantidad <= 0) {
        throw new IllegalArgumentException ("La cantidad debe ser mayor a 0.");
        
    }    
     
    int cantidadTotal = cantidad;

    for (DetallePedido detalleExistente : pedido.getDetalles()) {
        if (detalleExistente.getProducto().getId() == idProducto) {
            cantidadTotal += detalleExistente.getCantidad();
        }
    }

    if (cantidadTotal > producto.getStock()) {
        throw new StockInsuficienteException(
            "Stock Insuficiente. Stock disponible: " + producto.getStock());
    }

    DetallePedido detalle = new DetallePedido(producto, cantidad);

    pedido.agregarDetalle(detalle);
}

@Transactional
public void confirmarPedido(Pedido pedido) {

    if (pedido.getDetalles().isEmpty()) {

        throw new IllegalArgumentException("No se puede confirmar un pedido sin productos.");
    }

    for (DetallePedido detalle : pedido.getDetalles()) {

        Producto producto = detalle.getProducto();

        int cantidad = detalle.getCantidad();

        producto.setStock(producto.getStock() - cantidad);
        productoService.guardar(producto);
    }

    pedidos.add(pedido);
}

public List<Pedido> listarTodos() {
    return pedidos;
}

}
