package com.inventario.sistema_inventario.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.inventario.sistema_inventario.entity.Movimiento;

public interface MovimientoRepository extends JpaRepository<Movimiento, Long> {
}