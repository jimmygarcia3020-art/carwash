package com.elva.carwash.controller;

import com.elva.carwash.dto.AsignarTrabajadorDTO;
import com.elva.carwash.dto.AsignarClienteDTO;
import com.elva.carwash.model.Carro;
import com.elva.carwash.model.Cliente;
import com.elva.carwash.service.CarroService;
import com.elva.carwash.service.ClienteService;
import com.elva.carwash.service.TrabajadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/carro")

public class CarroController {
    private final CarroService carroService;
    private final ClienteService clienteService;
    private final TrabajadorService trabajadorService;

    public CarroController(CarroService carroService, ClienteService clienteService, TrabajadorService trabajadorService) {
        this.carroService = carroService;
        this.clienteService = clienteService;
        this.trabajadorService = trabajadorService;
    }

    @GetMapping
    public List<Carro> obtenerCarros() {
        return carroService.listarTodos();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Carro> obtenerCarroPorId(@PathVariable Integer id) {
        return carroService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crearCarro(@RequestBody Carro carro) {
        if (carro.getMarca() == null || carro.getMarca().isEmpty()) {
            return ResponseEntity.badRequest().body("El campo marca es obligatorio");
        }
        if (carro.getModelo() == null || carro.getModelo().isEmpty()) {
            return ResponseEntity.badRequest().body("El campo modelo es obligatorio");
        }


        //============================PLACA============================
        if (carro.getPlaca() == null) {
            return ResponseEntity.badRequest().body("El campo placa es obligatorio.");
        }
        // Convertir a mayúsculas
        String placaRaw = carro.getPlaca();
        String placa = placaRaw.toUpperCase();
        //Accion obligatoria de poner 6 digitos para la placa
        if (!placa.matches("^[A-Z0-9]{6}$")) {
            return ResponseEntity.badRequest().body("La placa debe tener 6 caracteres alfanuméricos.");
        }
        // FORMATEAR automáticamente: XXX-XXX
        String placaFormateada = placa.substring(0, 3) + "-" + placa.substring(3);
        //colocar
        carro.setPlaca(placaFormateada);
        //============================PLACA============================

        return ResponseEntity.ok(carroService.crearCarro(carro));
    }

    //=========Asignar Trabajadores===========
    @PutMapping("/asignar-trabajador")
    public ResponseEntity<?> asignarTrabajadores(@RequestBody AsignarTrabajadorDTO dto) {
        if (dto.getIdCarro() == null || dto.getIdExterior() == null || dto.getIdInterior() == null) {
            return ResponseEntity.badRequest().body("Debes enviar idCarro, idExterior e idInterior.");
        }

        try {
            carroService.asignarTrabajadores(dto);
        } catch (RuntimeException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }

        return ResponseEntity.ok("Trabajadores asignados correctamente.");
    }

    @PutMapping("/asignar-cliente")
    public ResponseEntity<?> asignarCliente(@RequestBody AsignarClienteDTO dto) {
        if (dto.getIdCarro() == null || dto.getIdCliente() == null) {
            return ResponseEntity.badRequest().body("Debes enviar idCarro e idCliente.");
        }

        Optional<Carro> carroOpt = carroService.buscarPorId(dto.getIdCarro());
        if (!carroOpt.isPresent()) {
            return ResponseEntity.badRequest().body("El carro no existe.");
        }

        Optional<Cliente> clienteOpt = clienteService.buscarPorId(dto.getIdCliente());
        if (!clienteOpt.isPresent()) {
            return ResponseEntity.badRequest().body("El cliente no existe.");
        }

        Carro carro = carroOpt.get();
        carro.setCliente(clienteOpt.get());
        carroService.crearCarro(carro);

        return ResponseEntity.ok("Cliente asignado correctamente.");
    }
}
