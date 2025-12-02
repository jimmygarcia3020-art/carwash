package com.elva.carwash.repository;

import com.elva.carwash.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.*;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente,Integer>{
}
