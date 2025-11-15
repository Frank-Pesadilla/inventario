package com.inventario.sistema_inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventario.sistema_inventario.entity.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
}