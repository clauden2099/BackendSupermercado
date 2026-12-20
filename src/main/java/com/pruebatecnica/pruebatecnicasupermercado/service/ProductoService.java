package com.pruebatecnica.pruebatecnicasupermercado.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.pruebatecnica.pruebatecnicasupermercado.dto.ProductoDto;

@Service
public class ProductoService implements IProductoService {

    @Override
    public List<ProductoDto> traerProductos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'traerProductos'");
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
