package com.example.demo1.controller;
import com.example.demo1.model.Libro;
import com.example.demo1.service.LibroServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/libros")
public class LibroControlador {
    private final LibroServicio servicio;

    public LibroControlador(LibroServicio servicio) {
        this.servicio = servicio;
    }

    // 1. Agregar libro — POST /libros
    @PostMapping
    public ResponseEntity<Object> agregarLibro(@RequestBody Libro libro) {
        Object resultado = servicio.agregarLibro(libro);
        if (resultado.toString().startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(resultado);
        }
        return ResponseEntity.ok(resultado);
    }

    // 2. Eliminar libro — DELETE /libros/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> eliminarLibro(@PathVariable int id) {
        Object resultado = servicio.eliminarLibro(id);
        if (resultado.toString().startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(resultado);
        }
        return ResponseEntity.ok(resultado);
    }

    // 3. Actualizar libro — PUT /libros
    @PutMapping
    public ResponseEntity<Object> actualizarLibro(@RequestBody Libro libro) {
        Object resultado = servicio.actualizarLibro(libro);
        if (resultado.toString().startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(resultado);
        }
        return ResponseEntity.ok(resultado);
    }

    // 4. Obtener todos los libros — GET /libros
    @GetMapping
    public ResponseEntity<Object> obtenerTodos() {
        Object resultado = servicio.obtenerTodos();
        if (resultado instanceof String s && s.startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(resultado);
        }
        return ResponseEntity.ok(resultado);
    }

    // 5. Obtener un libro por ID — GET /libros/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Object> obtenerPorId(@PathVariable int id) {
        Object resultado = servicio.obtenerPorId(id);
        if (resultado instanceof String s && s.startsWith("ERROR")) {
            return ResponseEntity.badRequest().body(resultado);
        }
        return ResponseEntity.ok(resultado);
    }
}
