package com.pruebatecnica.pruebatecnicasupermercado.service;

import java.util.List;

import com.pruebatecnica.pruebatecnicasupermercado.dto.SucursalDto;

public interface ISucursalService {

    List<SucursalDto> traerSucursales();

    SucursalDto crearSucursal(SucursalDto dto);

    SucursalDto actualizarSucursal(Long id, SucursalDto dto);

    void eliminarSucursal(Long id);

}
