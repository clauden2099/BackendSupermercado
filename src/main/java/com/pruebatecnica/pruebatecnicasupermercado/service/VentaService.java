package com.pruebatecnica.pruebatecnicasupermercado.service;

import java.util.ArrayList;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pruebatecnica.pruebatecnicasupermercado.Exception.NotFoundException;
import com.pruebatecnica.pruebatecnicasupermercado.dto.DetalleVentaDto;
import com.pruebatecnica.pruebatecnicasupermercado.dto.VentaDto;
import com.pruebatecnica.pruebatecnicasupermercado.mapper.Mapper;
import com.pruebatecnica.pruebatecnicasupermercado.model.DetalleVenta;
import com.pruebatecnica.pruebatecnicasupermercado.model.Producto;
import com.pruebatecnica.pruebatecnicasupermercado.model.Sucursal;
import com.pruebatecnica.pruebatecnicasupermercado.model.Venta;
import com.pruebatecnica.pruebatecnicasupermercado.repository.ProductoRepository;
import com.pruebatecnica.pruebatecnicasupermercado.repository.SucursalRepository;
import com.pruebatecnica.pruebatecnicasupermercado.repository.VentaRepository;

@Service
public class VentaService implements IVentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private SucursalRepository sucursalRepository;

    @Override
    public List<VentaDto> traerVetnas() {

        List<Venta> ventas = ventaRepository.findAll();
        List<VentaDto> ventasDto = new ArrayList<>();

        for (Venta venta : ventas) {
            ventasDto.add(Mapper.toDto(venta));
        }

        return ventasDto;
    }

    @Override
    public VentaDto crearVentas(VentaDto dto) {

        // 1. Validar los datos recibidos
        if (dto == null) {
            throw new IllegalArgumentException("VentaDto es null");
        }

        if (dto.getIdSucursal() == null) {
            throw new IllegalArgumentException("Debe indicar la sucursal");
        }

        if (dto.getDetalle() == null || dto.getDetalle().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe incluir al menos un producto");
        }

        // 2. Buscar la sucursal
        Sucursal sucursal = sucursalRepository
                .findById(dto.getIdSucursal())
                .orElseThrow(() -> new NotFoundException("Sucursal no encontrada"));

        // 3. Crear la venta
        Venta venta = new Venta();

        venta.setFecha(dto.getFecha());
        venta.setEstado(dto.getEstado());
        venta.setSucursal(sucursal);
        venta.setTotal(dto.getTotal());

        // 4. Crear los detalles
        List<DetalleVenta> detalles = new ArrayList<>();

        for (DetalleVentaDto detalleDto : dto.getDetalle()) {

            // Buscar producto por ID
            Producto producto = productoRepository
                    .findById(detalleDto.getIdProducto())
                    .orElseThrow(() -> new NotFoundException(
                            "Producto no encontrado: " +
                                    detalleDto.getIdProducto()));

            // Crear detalle de venta
            DetalleVenta detalle = new DetalleVenta();

            detalle.setProducto(producto);
            detalle.setPrecio(detalleDto.getPrecio());
            detalle.setCantidadProducto(
                    detalleDto.getCantidadProducto());

            // Asociar el detalle con la venta
            detalle.setVenta(venta);

            detalles.add(detalle);
        }

        // 5. Asociar los detalles
        venta.setDetalleVentas(detalles);

        // 6. Guardar la venta
        Venta ventaGuardada = ventaRepository.save(venta);

        return Mapper.toDto(ventaGuardada);
    }

    @Override
    public VentaDto actualizarVenta(Long id, VentaDto dto) {
        // Buscar la venta para acutlizarla
        Venta venta = ventaRepository.findById(id).orElse(null);
        if (venta == null) {
            throw new RuntimeException("Venta no econtrada");
        }

        if (dto.getFecha() != null) {
            venta.setFecha(dto.getFecha());
        }
        if (dto.getEstado() != null) {
            venta.setEstado(dto.getEstado());
        }
        if (dto.getTotal() != null) {
            venta.setTotal(dto.getTotal());
        }
        if (dto.getIdSucursal() != null) {
            Sucursal sucursal = sucursalRepository.findById(dto.getIdSucursal()).orElse(null);
            if (sucursal == null) {
                throw new NotFoundException("Sucursal no econtrada");
            }
            venta.setSucursal(sucursal);
        }

        return Mapper.toDto(ventaRepository.save(venta));
    }

    @Override
    public void eliminarVenta(Long id) {
        Venta v = ventaRepository.findById(id).orElse(null);
        if (v == null) {
            throw new RuntimeException("Venta no econtrada");
        }
        ventaRepository.delete(v);
    }

}
