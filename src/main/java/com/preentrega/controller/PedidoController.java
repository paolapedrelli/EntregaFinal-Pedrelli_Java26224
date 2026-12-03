package com.preentrega.controller;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.preentrega.model.Pedido;
import com.preentrega.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    public Pedido crearPedido() {
        return pedidoService.crearPedido();
    }

    @GetMapping
    public List<Pedido> listarPedidos() {
        return pedidoService.listarTodos();
    }

    @PostMapping("/{idPedido}/productos/{idProducto}")
    public void agregarProducto(
            @PathVariable int idPedido,
            @PathVariable int idProducto,
            @RequestParam int cantidad) {

        Pedido pedido = pedidoService.obtenerPorId(idPedido);

        pedidoService.agregarProducto(pedido, idProducto, cantidad);
    }

    @PostMapping("/{idPedido}/confirmar")
    public void confirmarPedido(@PathVariable int idPedido) {

        Pedido pedido = pedidoService.obtenerPorId(idPedido);

        pedidoService.confirmarPedido(pedido);
    }
}