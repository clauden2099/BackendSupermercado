package com.pruebatecnica.pruebatecnicasupermercado.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pruebatecnica.pruebatecnicasupermercado.dto.ProductoDto;
import com.pruebatecnica.pruebatecnicasupermercado.mapper.Mapper;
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crearProductos'");
    }

    @Override
    public ProductoDto actualizarProducto(Long id, ProductoDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actualizarProductos'");
    }

    @Override
    public void eliminarProducto(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'eliminarProductos'");
    }

}
