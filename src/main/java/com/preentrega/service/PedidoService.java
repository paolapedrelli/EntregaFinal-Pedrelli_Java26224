package com.preentrega.service;

import java.util.List;

import com.preentrega.exception.StockInsuficienteException;
import com.preentrega.model.DetallePedido;
import com.preentrega.model.Pedido;
import com.preentrega.model.Producto;
import com.preentrega.repository.PedidoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProductoService productoService;

    public PedidoService(PedidoRepository pedidoRepository, ProductoService productoService) {
        this.pedidoRepository = pedidoRepository;
        this.productoService = productoService;
    }

    public Pedido crearPedido() {
        Pedido pedido = new Pedido();
        return pedidoRepository.save(pedido);
    }

    public Pedido obtenerPorId(int id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "No se encontró el pedido con id " + id));
    }

    public void agregarProducto(Pedido pedido, int idProducto, int cantidad) {

        Producto producto = productoService.obtenerPorId(idProducto);

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a 0.");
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

        pedidoRepository.save(pedido);
    }

    @Transactional
    public void confirmarPedido(Pedido pedido) {

        if (pedido.getDetalles().isEmpty()) {
            throw new IllegalArgumentException("No se puede confirmar un pedido sin productos.");
        }

        if (pedido.isConfirmado()) {
            throw new IllegalArgumentException("El pedido ya fue confirmado.");
        }

        for (DetallePedido detalle : pedido.getDetalles()) {

            Producto producto = detalle.getProducto();

            if (detalle.getCantidad() > producto.getStock()) {
                throw new StockInsuficienteException(
                        "Stock insuficiente para el producto: " + producto.getNombre());
            }
        }

        for (DetallePedido detalle : pedido.getDetalles()) {

            Producto producto = detalle.getProducto();

            producto.setStock(producto.getStock() - detalle.getCantidad());
            productoService.guardar(producto);
        }

        pedido.setConfirmado(true);
        pedidoRepository.save(pedido);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }
}