package com.pruebatecnica.pruebatecnicasupermercado.service;

import java.util.List;

import com.pruebatecnica.pruebatecnicasupermercado.dto.ProductoDto;

public interface IProductoService {

    List<ProductoDto> traerProductos();

    ProductoDto crearProducto(ProductoDto dto);

    ProductoDto actualizarProducto(Long id, ProductoDto dto);

    void eliminarProducto(Long id);
}
