package com.elva.carwash.service;

import com.elva.carwash.model.Trabajador;
import com.elva.carwash.repository.TrabajadorRepository;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class TrabajadorService {
    private final TrabajadorRepository trabajadorRepository;

    public TrabajadorService(TrabajadorRepository trabajadorRepository) {
        this.trabajadorRepository = trabajadorRepository;
    }

    public List<Trabajador> listarTodos(){
        return trabajadorRepository.findAll();
    }

    public Optional<Trabajador> buscarPorId(Integer id){
        return trabajadorRepository.findById(id);
    }


    public Trabajador crearTrabajador(Trabajador trabajador){
        return trabajadorRepository.save(trabajador);
    }

    public Trabajador actualizarTrabajador(Integer id, Trabajador trabajador){
        trabajador.setId(id);
        return trabajadorRepository.save(trabajador);
    }

    public void eliminarTrabajador(Integer id){
        trabajadorRepository.deleteById(id);
    }
}
