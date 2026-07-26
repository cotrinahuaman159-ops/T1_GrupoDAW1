package com.condominio.cibertec.data.entity;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class Persona {

    private String nombre;

    private String apellido;

    private String dni;

    private String telefono;

    private String correo;
}