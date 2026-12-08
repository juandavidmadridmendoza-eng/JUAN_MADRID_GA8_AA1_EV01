
package com.bitssublimation_api.controller;

import com.bitssublimation_api.model.Producto;
import com.bitssublimation_api.repository.ProductoRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }
    @GetMapping("/{id}")
public ResponseEntity<Producto> obtenerProducto(@PathVariable Long id) {
    return productoRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());}
@PostMapping
public Producto crearProducto(@RequestBody Producto producto) {
    return productoRepository.save(producto);
    }
@PutMapping("/{id}")
public ResponseEntity<Producto> actualizarProducto(
        @PathVariable Long id,
        @RequestBody Producto productoActualizado) {

    return productoRepository.findById(id)
        .map(producto -> {
            producto.setNombre(productoActualizado.getNombre());
            producto.setDescripcion(productoActualizado.getDescripcion());
            producto.setCategoria(productoActualizado.getCategoria());
            producto.setColor(productoActualizado.getColor());
            producto.setTalla(productoActualizado.getTalla());
            producto.setPrecio(productoActualizado.getPrecio());
            producto.setStock(productoActualizado.getStock());

            return ResponseEntity.ok(
                productoRepository.save(producto)
            );
        })
        .orElseGet(() -> ResponseEntity.notFound().build()); }   

@DeleteMapping("/{id}")
public ResponseEntity<Void> eliminarProducto(
        @PathVariable Long id) {

    if (!productoRepository.existsById(id)) {
        return ResponseEntity.notFound().build();
    }

    productoRepository.deleteById(id);
    return ResponseEntity.noContent().build();
}
}