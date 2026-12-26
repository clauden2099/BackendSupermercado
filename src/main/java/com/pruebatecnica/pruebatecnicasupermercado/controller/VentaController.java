package com.pruebatecnica.pruebatecnicasupermercado.controller;

import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pruebatecnica.pruebatecnicasupermercado.dto.VentaDto;
import com.pruebatecnica.pruebatecnicasupermercado.service.IVentaService;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {

    @Autowired
    private IVentaService ventaService;

    @GetMapping
    public ResponseEntity<List<VentaDto>> traerVentas() {
        return ResponseEntity.ok(ventaService.traerVetnas());
    }

    /**
     * Crea una venta usando directamente VentaDTO en la request (opción simple, sin
     * request separado).
     * Se espera que el DTO traiga la información
     *
     */
    @PostMapping
    public ResponseEntity<VentaDto> create(@RequestBody VentaDto dto) {
        VentaDto created = ventaService.crearVentas(dto);
        return ResponseEntity.created(URI.create("/api/ventas/" + created.getId()))
                .body(created);
    }

    @PutMapping("/{id}")
    public VentaDto actualizar(@PathVariable Long id, @RequestBody VentaDto dto) {
        // Actualiza fecha, estado, idSucursal, total y reemplaza el detalle

        return ventaService.actualizarVenta(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        ventaService.eliminarVenta(id);
        return ResponseEntity.noContent().build();
    }

}
