package com.example.demo1.service;
import com.example.demo1.model.Libro;
import com.example.demo1.repository.LibroRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroServicio {

    private final LibroRepositorio repositorio;

    public LibroServicio(LibroRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    // AGREGAR LIBRO

    public String agregarLibro(Libro libro) {
        // 1. ¿Datos completos?
        if (libro.getTitulo() == null || libro.getTitulo().isBlank() ||
                libro.getAutor()  == null || libro.getAutor().isBlank()  ||
                libro.getGenero() == null || libro.getGenero().isBlank() ||
                libro.getFormato()== null || libro.getFormato().isBlank()) {
            return "ERROR: El libro debe tener todos sus datos completos (titulo, autor, genero, formato).";
        }

        // 2. No puede haber libros de Colleen Hoover
        if (libro.getAutor().equalsIgnoreCase("Colleen Hoover")) {
            return "ERROR: No se permiten libros de Colleen Hoover en esta biblioteca.";
        }

        // 3. El nombre del autor tiene más de 100 caracteres?
        if (libro.getAutor().length() > 100) {
            return "ERROR: El nombre del autor no puede tener más de 100 caracteres.";
        }

        // 4. ¿Es digital?
        if ("digital".equalsIgnoreCase(libro.getFormato())) {
            return "ERROR: No se pueden agregar libros en formato digital.";
        }

        // 5. Es físico? (validación: solo se aceptan físicos o digital, si no es ninguno)
        if (!"fisico".equalsIgnoreCase(libro.getFormato())) {
            return "ERROR: El formato debe ser 'fisico' o 'digital'.";
        }

        // 6. Vives en Ensenada?
        // (Validación de negocio: solo usuarios de Ensenada pueden agregar libros)
        // Se asume true para esta implementación — ajusta según tu lógica de usuario.
        boolean viveEnEnsenada = true;
        if (!viveEnEnsenada) {
            return "ERROR: Solo los usuarios de Ensenada pueden agregar libros.";
        }

        repositorio.agregar(libro);
        return "OK: Libro agregado exitosamente.";
    }

    //ELIMINAR LIBRO

    public String eliminarLibro(int id) {
        // 1. ¿El libro existe?
        Optional<Libro> libroOpt = repositorio.obtenerPorId(id);
        if (libroOpt.isEmpty()) {
            return "ERROR: No existe un libro con el id " + id + ".";
        }

        // 2. ¿Me prestas dinero? (regla de negocio divertida — bloquea la eliminación)
        boolean prestaDinero = false;
        if (!prestaDinero) {
            return "ERROR: Primero préstame dinero y luego hablamos de eliminar libros.";
        }

        // 3. ¿Tienes permisos?
        boolean tienePermisos = true;
        if (!tienePermisos) {
            return "ERROR: No tienes permisos para eliminar libros.";
        }

        // 4. Solo se pueden eliminar libros de Gege Akutami
        Libro libro = libroOpt.get();
        if (!libro.getAutor().equalsIgnoreCase("Gege Akutami")) {
            return "ERROR: Solo se pueden eliminar libros del autor Gege Akutami.";
        }

        // 5. ¿Es digital?
        if ("digital".equalsIgnoreCase(libro.getFormato())) {
            return "ERROR: No se pueden eliminar libros en formato digital.";
        }

        repositorio.eliminar(id);
        return "OK: Libro eliminado exitosamente.";
    }

    // ACTUALIZAR LIBRO

    public String actualizarLibro(Libro libroActualizado) {
        // 1. ¿El libro existe?
        if (!repositorio.existeId(libroActualizado.getId())) {
            return "ERROR: No existe un libro con el id " + libroActualizado.getId() + ".";
        }

        // 2. Los datos a cambiar no son null
        if (libroActualizado.getTitulo() == null || libroActualizado.getAutor() == null ||
                libroActualizado.getGenero() == null || libroActualizado.getFormato() == null) {
            return "ERROR: Los datos a actualizar no pueden ser null.";
        }

        // 3. ¿El nombre del autor tiene más de 100 caracteres?
        if (libroActualizado.getAutor().length() > 100) {
            return "ERROR: El nombre del autor no puede tener más de 100 caracteres.";
        }

        // 4. ¿La autora es Colleen Hoover?
        if (libroActualizado.getAutor().equalsIgnoreCase("Colleen Hoover")) {
            return "ERROR: No se puede asignar a Colleen Hoover como autora de un libro.";
        }

        repositorio.actualizar(libroActualizado);
        return "OK: Libro actualizado exitosamente.";
    }

    //OBTENER TODOS LOS LIBROS

    public Object obtenerTodos() {
        List<Libro> libros = repositorio.obtenerTodos();

        // 1. ¿Hay libros?
        if (libros.isEmpty()) {
            return "ERROR: No hay libros en la biblioteca.";
        }

        // 2. ¿Tienes permisos?
        boolean tienePermisos = true;
        if (!tienePermisos) {
            return "ERROR: No tienes permisos para ver los libros.";
        }

        // 3. Debe haber menos de 2,000 libros
        if (libros.size() >= 2000) {
            return "ERROR: La biblioteca excede el límite de 2,000 libros permitidos.";
        }

        // 4. ¿Hay pan en casa?
        boolean hayPan = true;
        if (!hayPan) {
            return "ERROR: No hay pan en casa. Ve por pan y luego consulta los libros.";
        }

        // 5. ¿Hay más libros digitales que físicos?
        long digitales = repositorio.contarDigitales();
        long fisicos = libros.size() - digitales;
        if (digitales > fisicos) {
            return "ERROR: Hay más libros digitales que físicos. No se puede mostrar el catálogo.";
        }

        return libros;
    }

    //OBTENER LIBRO POR ID

    public Object obtenerPorId(int id) {
        // 1. ¿El id tiene un libro asignado?
        Optional<Libro> libroOpt = repositorio.obtenerPorId(id);
        if (libroOpt.isEmpty()) {
            return "ERROR: No existe un libro con el id " + id + ".";
        }

        // 2. ¿Quieres cookies?
        boolean quiereCookies = true;
        if (!quiereCookies) {
            return "ERROR: Debes aceptar las cookies para ver el libro.";
        }

        // 3. ¿Hay matcha en casa?
        boolean hayMatcha = true;
        if (!hayMatcha) {
            return "ERROR: No hay matcha en casa. Requisito indispensable para ver este libro.";
        }

        // 4. ¿No hay ids duplicados?
        if (repositorio.hayIdsDuplicados(id)) {
            return "ERROR: Se encontraron IDs duplicados. Contacta al administrador.";
        }

        return libroOpt.get();
    }
}
