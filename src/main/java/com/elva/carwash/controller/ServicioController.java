package com.elva.carwash.controller;

import com.elva.carwash.model.Servicio;
import com.elva.carwash.service.ServicioService;
import com.elva.carwash.dto.CrearServicioDTO;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/servicios")
public class ServicioController {

    private final ServicioService servicioService;

    public ServicioController(ServicioService servicioService) {
        this.servicioService = servicioService;
    }

    //Crear servicio
    @PostMapping
    public Servicio crearServicio(@RequestBody CrearServicioDTO dto) {

        return servicioService.crearServicio(
                dto.getIdCarro(),
                dto.getTipoVehiculo(),
                dto.getTipoServicio()
        );
    }

    //Pasar a proceso
    @PutMapping("/{id}/proceso")
    public Servicio pasarAProceso(@PathVariable Integer id) {
        return servicioService.pasarAProceso(id);
    }

    //Terminar servicio
    @PutMapping("/{id}/terminar")
    public Servicio terminar(@PathVariable Integer id) {
        return servicioService.terminarServicio(id);
    }
}