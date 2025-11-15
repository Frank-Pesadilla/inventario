package com.inventario.sistema_inventario.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.inventario.sistema_inventario.entity.*;
import com.inventario.sistema_inventario.repository.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class InventarioController {
    
    @Autowired
    private ProductoRepository productoRepository;
    
    @Autowired
    private MovimientoRepository movimientoRepository;
    
    @Autowired
    private TipoMovimientoRepository tipoMovimientoRepository;
    
    // 1. Crear producto
    @PostMapping("/productos")
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        Producto nuevoProducto = productoRepository.save(producto);
        return ResponseEntity.ok(nuevoProducto);
    }
    
    // 2. Consultar inventario
    @GetMapping("/inventario")
    public ResponseEntity<List<Producto>> consultarInventario() {
        return ResponseEntity.ok(productoRepository.findAll());
    }
    
    // 3. Registrar movimiento de entrada
    @PostMapping("/movimientos/entrada")
    public ResponseEntity<Movimiento> registrarEntrada(@RequestBody Map<String, Object> request) {
        Long productoId = Long.valueOf(request.get("productoId").toString());
        Integer cantidad = Integer.valueOf(request.get("cantidad").toString());
        String observaciones = request.get("observaciones").toString();
        
        Producto producto = productoRepository.findById(productoId).orElseThrow();
        TipoMovimiento tipoEntrada = tipoMovimientoRepository.findByNombre("ENTRADA");
        
        // Actualizar cantidad en producto
        producto.setCantidad(producto.getCantidad() + cantidad);
        productoRepository.save(producto);
        
        // Crear movimiento
        Movimiento movimiento = new Movimiento();
        movimiento.setProducto(producto);
        movimiento.setTipoMovimiento(tipoEntrada);
        movimiento.setCantidad(cantidad);
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setObservaciones(observaciones);
        
        return ResponseEntity.ok(movimientoRepository.save(movimiento));
    }
    
    // 4. Registrar movimiento de salida
    @PostMapping("/movimientos/salida")
    public ResponseEntity<Movimiento> registrarSalida(@RequestBody Map<String, Object> request) {
        Long productoId = Long.valueOf(request.get("productoId").toString());
        Integer cantidad = Integer.valueOf(request.get("cantidad").toString());
        String observaciones = request.get("observaciones").toString();
        
        Producto producto = productoRepository.findById(productoId).orElseThrow();
        TipoMovimiento tipoSalida = tipoMovimientoRepository.findByNombre("SALIDA");
        
        // Validar stock
        if (producto.getCantidad() < cantidad) {
            return ResponseEntity.badRequest().build();
        }
        
        // Actualizar cantidad en producto
        producto.setCantidad(producto.getCantidad() - cantidad);
        productoRepository.save(producto);
        
        // Crear movimiento
        Movimiento movimiento = new Movimiento();
        movimiento.setProducto(producto);
        movimiento.setTipoMovimiento(tipoSalida);
        movimiento.setCantidad(cantidad);
        movimiento.setFecha(LocalDateTime.now());
        movimiento.setObservaciones(observaciones);
        
        return ResponseEntity.ok(movimientoRepository.save(movimiento));
    }
    
    // 5. Consultar historial de movimientos
    @GetMapping("/movimientos")
    public ResponseEntity<List<Movimiento>> consultarMovimientos() {
        return ResponseEntity.ok(movimientoRepository.findAll());
    }
}