package com.pruebatecnica.pruebatecnicasupermercado.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pruebatecnica.pruebatecnicasupermercado.Exception.NotFoundException;
import com.pruebatecnica.pruebatecnicasupermercado.dto.ProductoDto;
import com.pruebatecnica.pruebatecnicasupermercado.mapper.Mapper;
import com.pruebatecnica.pruebatecnicasupermercado.model.Producto;
import com.pruebatecnica.pruebatecnicasupermercado.repository.ProductoRepository;

@Service
public class ProductoService implements IProductoService {

    // Se hace la inyección de dependencias del repositorio
    @Autowired
    private ProductoRepository productoRepository;

    @Override
    public List<ProductoDto> traerProductos() {
        return productoRepository.findAll().stream().map(Mapper::toDto).toList();
    }

    @Override
    public ProductoDto crearProducto(ProductoDto dto) {
        Producto producto = Producto.builder().nombre(dto.getNombre()).categoria(dto.getCategoria())
                .precio(dto.getPrecio()).cantidad(dto.getCantidad()).build();
        return Mapper.toDto(productoRepository.save(producto));
    }

    @Override
    public ProductoDto actualizarProducto(Long id, ProductoDto dto) {
        // Vamos a buscar si exixte ese producto
        Producto prod = productoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Producto no econtrado"));

        prod.setNombre(dto.getNombre());
        prod.setCategoria(dto.getCategoria());
        prod.setCantidad(dto.getCantidad());
        prod.setPrecio(dto.getPrecio());

        return Mapper.toDto(productoRepository.save(prod));

    }

    @Override
    public void eliminarProducto(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new NotFoundException("Producto no econtrado para la eliminación");
        }
        productoRepository.deleteById(id);
    }

}
