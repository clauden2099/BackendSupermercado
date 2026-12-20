package com.pruebatecnica.pruebatecnicasupermercado.dto;

import java.time.LocalDate;
import java.util.List;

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
public class VentaDto {
    // Datos de la venta
    private Long id;
    private LocalDate fecha;
    private String estado;
    private Double total;

    // Datos de la sucursal
    private Long idSucursal;

    // Lista de detalles
    private List<DetalleVentaDto> detalle;

}
