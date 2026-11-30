package com.preentrega.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.preentrega.exception.ProductoNoEncontradoException;
import com.preentrega.model.Producto;
import com.preentrega.repository.ProductoRepository;
import com.preentrega.util.Validador;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }


    public Producto guardar (Producto p) {
        
        Validador.validarNombre(p.getNombre());
        Validador.validarPrecio(p.getPrecio());
        Validador.validarStock(p.getStock());
        Validador.validarCategoria(p.getCategoria());

        return productoRepository.save(p);
    }


    public List<Producto> listarTodos(){
        return productoRepository.findAll();
    }

    public Producto obtenerPorId(int id) {
        return productoRepository.findById(id)
            .orElseThrow(() -> new ProductoNoEncontradoException(
                    "No se encontro un producto con el id " + id));
    }

    
    public Producto actualizar(int id,Producto datos){
        
        Producto p = obtenerPorId(id);

        
        Validador.validarNombre(datos.getNombre());
        Validador.validarPrecio(datos.getPrecio());
        Validador.validarStock(datos.getStock());
        Validador.validarCategoria(datos.getCategoria());

        
        p.setNombre(datos.getNombre());
        p.setPrecio(datos.getPrecio());
        p.setStock(datos.getStock());
        p.setCategoria(datos.getCategoria());

        return productoRepository.save(p);

    }

    // DELETE: eliminar un producto por ID
    public void eliminar(int id){
        Producto p = obtenerPorId(id);
        productoRepository.delete(p);
    }

    
}
