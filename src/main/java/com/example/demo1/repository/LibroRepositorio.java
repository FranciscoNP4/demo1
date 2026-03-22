package com.example.demo1.repository;
import com.example.demo1.model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LibroRepositorio {
    private final List<Libro> libros = new ArrayList<>();

    public List<Libro> obtenerTodos() {
        return libros;
    }

    public Optional<Libro> obtenerPorId(int id) {
        return libros.stream()
                .filter(l -> l.getId() == id)
                .findFirst();
    }

    public boolean existeId(int id) {
        return libros.stream().anyMatch(l -> l.getId() == id);
    }

    public boolean hayIdsDuplicados(int id) {
        return libros.stream().filter(l -> l.getId() == id).count() > 1;
    }

    public void agregar(Libro libro) {
        libros.add(libro);
    }

    public void eliminar(int id) {
        libros.removeIf(l -> l.getId() == id);
    }

    public void actualizar(Libro libroActualizado) {
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getId() == libroActualizado.getId()) {
                libros.set(i, libroActualizado);
                return;
            }
        }
    }

    public long contarDigitales() {
        return libros.stream()
                .filter(l -> "digital".equalsIgnoreCase(l.getFormato()))
                .count();
    }
}
