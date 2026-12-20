package com.pruebatecnica.pruebatecnicasupermercado.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pruebatecnica.pruebatecnicasupermercado.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Buscar producto por nombre
    Optional<Producto> findByNombre(String nombre);

}
