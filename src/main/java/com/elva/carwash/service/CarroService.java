package com.elva.carwash.service;

import com.elva.carwash.dto.AsignarTrabajadorDTO;
import com.elva.carwash.model.Carro;
import com.elva.carwash.model.Servicio;
import com.elva.carwash.model.Trabajador;
import com.elva.carwash.repository.CarroRepository;
import com.elva.carwash.repository.ServicioRepository;
import com.elva.carwash.repository.TrabajadorRepository;
import org.springframework.stereotype.Service;
import java.util.*;


@Service
public class CarroService {
    private final CarroRepository carroRepository;
    private final TrabajadorRepository trabajadorRepository;
    private final ServicioRepository servicioRepository;

    public CarroService(CarroRepository carroRepository, TrabajadorRepository trabajadorRepository,  ServicioRepository servicioRepository) {
        this.carroRepository = carroRepository;
        this.trabajadorRepository = trabajadorRepository;
        this.servicioRepository = servicioRepository;
    }

    //Listar todos los carros
    public List<Carro> listarTodos(){
        return carroRepository.findAll();
    }

    //Obtener carro por id
    public Optional<Carro> buscarPorId(Integer id){
        return carroRepository.findById(id);
    }

    //Obtener carro por placa
    public List<Carro> buscarPorPlaca(String placa){
        return carroRepository.findByPlaca(placa);
    }

    //Crear carro
    public Carro crearCarro(Carro carro){return carroRepository.save(carro);}

    //Actualizar Carro
    public Carro actualizarCarro(Integer id, Carro carro){
        carro.setId(id);
        return carroRepository.save(carro);
    }

    //Eliminar Carro
    public void eliminarCarro(Integer id){carroRepository.deleteById(id);}

    public void asignarTrabajadores(AsignarTrabajadorDTO dto) {
        Carro carro = carroRepository.findById(dto.getIdCarro())
                .orElseThrow(() -> new RuntimeException("Trabajador no encontrado"));

        Trabajador vetExterior = trabajadorRepository.findById(dto.getIdExterior())
                .orElseThrow(() -> new RuntimeException("Trabajador de limpieza exterior no encontrado"));

        Trabajador vetInterior = trabajadorRepository.findById(dto.getIdInterior())
                .orElseThrow(() -> new RuntimeException("Trabajador de limpieza interior no encontrado"));

        carro.setExteriorLimpieza(vetExterior);
        carro.setInteriorLimpieza(vetInterior);
        carroRepository.save(carro);

        // ============= cambio automatico de pendiente a proceso===================
        Servicio servicio = servicioRepository
                .findByCarroIdAndEstado(carro.getId(), "PENDIENTE")
                .orElseThrow(() -> new RuntimeException(
                        "No hay servicio pendiente para este carro"
                ));

        servicio.pasarAProceso();
        servicioRepository.save(servicio);
        //=======================================================================
    }



}
