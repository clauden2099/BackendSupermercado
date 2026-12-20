package com.pruebatecnica.pruebatecnicasupermercado.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pruebatecnica.pruebatecnicasupermercado.Exception.NotFoundException;
import com.pruebatecnica.pruebatecnicasupermercado.dto.SucursalDto;
import com.pruebatecnica.pruebatecnicasupermercado.mapper.Mapper;
import com.pruebatecnica.pruebatecnicasupermercado.model.Sucursal;
import com.pruebatecnica.pruebatecnicasupermercado.repository.SucursalRepository;

@Service
public class SucursalService implements ISucursalService {

    @Autowired
    private SucursalRepository repo;

    @Override
    public List<SucursalDto> traerSucursales() {
        return repo.findAll()
                .stream()
                .map(Mapper::toDto)
                .toList();
    }

    @Override
    public SucursalDto crearSucursal(SucursalDto sucursalDto) {
        Sucursal suc = Sucursal.builder()
                .nombre(sucursalDto.getNombre())
                .direccion(sucursalDto.getDireccion())
                .build();

        return Mapper.toDto(repo.save(suc));
    }

    @Override
    public SucursalDto actualizarSucursal(Long id, SucursalDto sucursalDto) {
        Sucursal suc = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        suc.setNombre(sucursalDto.getNombre());
        suc.setDireccion(sucursalDto.getDireccion());

        return Mapper.toDto(repo.save(suc));
    }

    @Override
    public void eliminarSucursal(Long id) {
        if (!repo.existsById(id))
            throw new NotFoundException("Sucursal no encontrada");

        repo.deleteById(id);
    }

}
