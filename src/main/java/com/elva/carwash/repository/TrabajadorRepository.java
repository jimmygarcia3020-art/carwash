package com.elva.carwash.repository;

import com.elva.carwash.model.Trabajador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface TrabajadorRepository extends JpaRepository<Trabajador, Integer> {
}
