package com.pruebatecnica.pruebatecnicasupermercado.service;

import java.util.List;

import com.pruebatecnica.pruebatecnicasupermercado.dto.VentaDto;

public interface IVentaService {

    List<VentaDto> traerVetnas();

    VentaDto crearVentas(VentaDto dto);

    VentaDto actualizarVenta(Long id, VentaDto dto);

    void eliminarVenta(Long id);
}
