package com.pruebatecnica.pruebatecnicasupermercado.mapper;

import java.util.stream.Collectors;

import com.pruebatecnica.pruebatecnicasupermercado.dto.DetalleVentaDto;
import com.pruebatecnica.pruebatecnicasupermercado.dto.ProductoDto;
import com.pruebatecnica.pruebatecnicasupermercado.dto.SucursalDto;
import com.pruebatecnica.pruebatecnicasupermercado.dto.VentaDto;
import com.pruebatecnica.pruebatecnicasupermercado.model.Producto;
import com.pruebatecnica.pruebatecnicasupermercado.model.Sucursal;
import com.pruebatecnica.pruebatecnicasupermercado.model.Venta;

public class Mapper {

    // Mapeo de producto a ProductoDtop
    public static ProductoDto toDto(Producto producto) {
        if (producto == null)
            return null;

        return ProductoDto.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .categoria(producto.getCategoria())
                .precio(producto.getPrecio())
                .build();
    }

    // Mapeo de Venta a VentaDto
    public static VentaDto toDto(Venta venta) {
        if (venta == null)
            return null;

        var detalle = venta.getDetalleVentas().stream()
                .map(t -> DetalleVentaDto.builder().id(t.getId())
                        .idProducto(t.getProducto().getId())
                        .nombreProducto(t.getProducto().getNombre()).cantidadProducto(t.getCantidadProducto())
                        .precio(t.getPrecio())
                        .subtotal(t.getProducto().getPrecio() * t.getCantidadProducto()).build())
                .collect(Collectors.toList());

        var total = detalle.stream().map(DetalleVentaDto::getSubtotal).reduce(0.0, Double::sum);

        return VentaDto.builder().id(venta.getId()).fecha(venta.getFecha()).idSucursal(venta.getSucursal().getId())
                .estado(venta.getEstado()).detalle(detalle).total(total).build();
    }

    // Mapeo de Sucursal a SucursalDto
    public static SucursalDto toDto(Sucursal sucursal) {
        if (sucursal == null)
            return null;

        return SucursalDto.builder()
                .id(sucursal.getId())
                .nombre(sucursal.getNombre())
                .direccion(sucursal.getDireccion())
                .build();
    }

}
