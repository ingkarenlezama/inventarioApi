package com.ejemplo.inventarioapi.repository;

import com.ejemplo.inventarioapi.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}