package com.pruebatecnica.pruebatecnicasupermercado.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetalleVentaDto {
    private Long id;
    // ID del producto que se está vendiendo
    private Long idProducto;
    private String nombreProducto;
    private Integer cantidadProducto;
    private Double precio;
    private Double subtotal;
}
