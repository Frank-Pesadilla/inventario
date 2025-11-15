package com.inventario.sistema_inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventario.sistema_inventario.entity.TipoMovimiento;

public interface TipoMovimientoRepository extends JpaRepository<TipoMovimiento, Long> {
    TipoMovimiento findByNombre(String nombre);
}