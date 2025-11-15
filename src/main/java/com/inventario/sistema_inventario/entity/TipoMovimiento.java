package com.inventario.sistema_inventario.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "tipo_movimiento")
public class TipoMovimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tipo_movimiento_id")
    private Long tipoMovimientoId;
    
    private String nombre;
    private String descripcion;
}