package com.networkx.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Clase que representa la entidad Usuario en la base de datos.
 * Contiene los atributos básicos: id, nombre y correo.
 * Se utiliza en el módulo CRUD para gestionar usuarios.
 */
@Entity
public class Usuario {

    /**
     * Identificador único del usuario (Primary Key).
     * Se genera automáticamente con estrategia de incremento.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nombre completo del usuario.
     */
    private String nombre;

    /**
     * Correo electrónico del usuario.
     */
    private String correo;

    // -------------------- Getters y Setters --------------------

    /**
     * Devuelve el ID del usuario.
     * @return id del usuario
     */
    public Long getId() {
        return id;
    }

    /**
     * Asigna un nuevo ID al usuario.
     * @param id identificador único
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Devuelve el nombre del usuario.
     * @return nombre del usuario
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Asigna un nuevo nombre al usuario.
     * @param nombre nombre completo
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el correo del usuario.
     * @return correo electrónico
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Asigna un nuevo correo al usuario.
     * @param correo dirección de correo electrónico
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }
}