package com.elva.carwash.repository;

import com.elva.carwash.model.Comprobante;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComprobanteRepository extends JpaRepository<Comprobante, Integer> {
    Optional<Comprobante> findByServicioId(Integer servicioId);
}
