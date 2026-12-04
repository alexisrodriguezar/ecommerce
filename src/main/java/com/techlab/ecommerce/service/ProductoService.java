package com.techlab.ecommerce.service;

import com.techlab.ecommerce.exception.ProductoDuplicadoException;
import com.techlab.ecommerce.exception.ProductoNoEncontradoException;
import com.techlab.ecommerce.model.Producto;
import com.techlab.ecommerce.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public Producto obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontradoException("No se encontró el producto con ID: " + id));
    }

    public Producto crear(Producto producto) {
        if (productoRepository.existsByNombreIgnoreCase(producto.getNombre().trim())) {
            throw new ProductoDuplicadoException("Ya existe un producto con el nombre: " + producto.getNombre());
        }
        producto.setNombre(producto.getNombre().trim());
        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto existente = obtenerPorId(id);

        if (!existente.getNombre().equalsIgnoreCase(datos.getNombre().trim())
                && productoRepository.existsByNombreIgnoreCase(datos.getNombre().trim())) {
            throw new ProductoDuplicadoException("Ya existe otro producto con el nombre: " + datos.getNombre());
        }

        existente.setNombre(datos.getNombre().trim());
        existente.setDescripcion(datos.getDescripcion());
        existente.setPrecio(datos.getPrecio());
        existente.setCategoria(datos.getCategoria());
        existente.setImagenUrl(datos.getImagenUrl());
        existente.setStock(datos.getStock());

        return productoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Producto existente = obtenerPorId(id);
        productoRepository.delete(existente);
    }
}