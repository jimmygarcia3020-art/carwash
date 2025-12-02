package com.elva.carwash.repository;

import com.elva.carwash.model.Servicio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {

    Optional<Servicio> findByCarroIdAndEstado(Integer carroId, String estado);
}