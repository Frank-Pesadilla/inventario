package com.inventario.sistema_inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventario.sistema_inventario.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}