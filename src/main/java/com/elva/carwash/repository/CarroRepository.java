package com.elva.carwash.repository;

import com.elva.carwash.model.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;
@Repository

public interface CarroRepository extends JpaRepository<Carro,Integer> {
    List<Carro> findByPlaca(String placa);
}
