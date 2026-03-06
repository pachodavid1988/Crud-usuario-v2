package com.networkx.repository;

import com.networkx.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Interfaz que define el repositorio de la entidad Usuario.
 * Extiende JpaRepository para proporcionar operaciones CRUD
 * (crear, leer, actualizar y eliminar) sobre la tabla Usuario.
 *
 * Spring Data JPA se encarga de generar automáticamente
 * las implementaciones de los métodos básicos.
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // No es necesario declarar métodos aquí porque JpaRepository
    // ya incluye las operaciones básicas de CRUD.
    // Ejemplo: findAll(), findById(), save(), deleteById(), etc.
}