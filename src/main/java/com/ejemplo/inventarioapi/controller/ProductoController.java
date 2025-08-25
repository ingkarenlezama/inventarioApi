package com.ejemplo.inventarioapi.controller;

import com.ejemplo.inventarioapi.model.Producto;
import com.ejemplo.inventarioapi.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepo;

    @GetMapping
    public List<Producto> getAll() {
        return productoRepo.findAll();
    }

    @PostMapping
    public Producto create(@RequestBody Producto producto) {
        return productoRepo.save(producto);
    }

    @PutMapping("/{id}")
    public Producto update(@PathVariable Long id, @RequestBody Producto nuevo) {
        return productoRepo.findById(id).map(p -> {
            p.setNombre(nuevo.getNombre());
            p.setDescripcion(nuevo.getDescripcion());
            p.setCantidad(nuevo.getCantidad());
            p.setPrecio(nuevo.getPrecio());
            return productoRepo.save(p);
        }).orElseThrow();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productoRepo.deleteById(id);
    }
}