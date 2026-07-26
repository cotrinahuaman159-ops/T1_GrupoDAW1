package com.condominio.cibertec.domain.service;

import com.condominio.cibertec.data.entity.Trabajador;

import java.util.List;

public interface TrabajadorService {
    List<Trabajador> obtenerTodos();
    Trabajador obtenerPorId(Integer id);
    Trabajador crear(Trabajador trabajador);
    Trabajador actualizar(Integer id, Trabajador trabajador);
    void eliminar(Integer id);
}