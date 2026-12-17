package com.pruebatecnica.pruebatecnicasupermercado.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pruebatecnica.pruebatecnicasupermercado.model.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

}
