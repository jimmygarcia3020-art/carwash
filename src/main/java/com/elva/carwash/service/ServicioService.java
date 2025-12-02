package com.elva.carwash.service;

import com.elva.carwash.dto.CalculadoraPrecioDTO;
import com.elva.carwash.model.Carro;
import com.elva.carwash.model.Servicio;
import com.elva.carwash.repository.CarroRepository;
import com.elva.carwash.repository.ServicioRepository;
import org.springframework.stereotype.Service;

@Service
public class ServicioService {

    private final ServicioRepository servicioRepository;
    private final CarroRepository carroRepository;

    public ServicioService(ServicioRepository servicioRepository,
                           CarroRepository carroRepository) {
        this.servicioRepository = servicioRepository;
        this.carroRepository = carroRepository;
    }

    // crear servicio
    public Servicio crearServicio(Integer idCarro,
                                  String tipoVehiculo,
                                  String tipoServicio) {

        Carro carro = carroRepository.findById(idCarro)
                .orElseThrow(() -> new RuntimeException("Carro no encontrado"));

        Servicio servicio = new Servicio();
        servicio.setCarro(carro);
        servicio.setTipoVehiculo(tipoVehiculo);
        servicio.setTipoServicio(tipoServicio);

        servicio.setPrecio(
                CalculadoraPrecioDTO.obtenerPrecio(
                        tipoServicio,
                        tipoVehiculo
                )
        );

        return servicioRepository.save(servicio);
    }

    // Cambiar a proceso cuando se asignan trabajadores
    public Servicio pasarAProceso(Integer idServicio) {

        Servicio servicio = servicioRepository.findById(idServicio)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        servicio.pasarAProceso();
        return servicioRepository.save(servicio);
    }

    // terminar el proceso cuando se envia el put
    public Servicio terminarServicio(Integer idServicio) {

        Servicio servicio = servicioRepository.findById(idServicio)
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        servicio.terminar();
        return servicioRepository.save(servicio);
    }
}