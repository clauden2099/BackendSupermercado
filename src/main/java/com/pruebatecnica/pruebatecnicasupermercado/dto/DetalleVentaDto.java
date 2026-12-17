package com.pruebatecnica.pruebatecnicasupermercado.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DetalleVentaDto {
    private Long id;
    private String nombreProducto;
    private Integer cantidadProducto;
    private Double precio;
    private Double subtotal;
}
