package com.elva.carwash.controller;

import com.elva.carwash.model.Trabajador;
import com.elva.carwash.service.TrabajadorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/trabajador")
public class TrabajadorController {

    private final TrabajadorService trabajadorService;

    public TrabajadorController(TrabajadorService  trabajadorService) {
        this.trabajadorService = trabajadorService;
    }

    @GetMapping
    public List<Trabajador> listar(){
        return trabajadorService.listarTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Trabajador> obtenerTrabajadorPorId(@PathVariable Integer id){
        return trabajadorService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crearTrabajador(@RequestBody Trabajador trabajador){

        if (trabajador.getNombre() == null || trabajador.getNombre().isEmpty()) {
            return ResponseEntity.badRequest().body("El campo nombre es obligatorio.");
        }

        if (trabajador.getApellido() == null || trabajador.getApellido().isEmpty()) {
            return ResponseEntity.badRequest().body("El campo apellido es obligatorio.");
        }

        //====================DNI====================
        if(trabajador.getDni()==null || !trabajador.getDni().matches("\\d{8}")) {
            return ResponseEntity.badRequest().body("El DNI debe tener 8 digitos y ser solo numeros.");
        }
        //====================DNI====================

        // Validación estricta (solo mayúsculas exactas)
        try {
            trabajador.setLimpieza(
                    Trabajador.Limpieza.valueOf(trabajador.getLimpieza().toString())
            );
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(
                    "Asignacion de trabajo invalido solo es: INTERIOR o EXTERIOR (en mayúsculas exactas)."
            );
        }

        return ResponseEntity.ok(trabajadorService.crearTrabajador(trabajador));
    }
}
