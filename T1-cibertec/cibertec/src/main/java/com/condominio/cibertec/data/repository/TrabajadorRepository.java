package com.condominio.cibertec.data.repository;

import com.condominio.cibertec.data.entity.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrabajadorRepository extends JpaRepository<Trabajador, Integer> {
}