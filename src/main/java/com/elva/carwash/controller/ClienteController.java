package com.elva.carwash.controller;

import com.elva.carwash.model.Cliente;
import com.elva.carwash.service.ClienteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cliente")

public class ClienteController {
    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping
    public List<Cliente> obtenerClientes(){
        return clienteService.listarTodos();
    }
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerClientePorId(@PathVariable Integer id){
        return clienteService.buscarPorId(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crearCliente(@RequestBody Cliente cliente){
        if(cliente.getNombre()==null || cliente.getNombre().isEmpty()){
            return ResponseEntity.badRequest().body("El campo nombre es obligatorio");
        }
        if(cliente.getApellido()==null || cliente.getApellido().isEmpty()){
            return ResponseEntity.badRequest().body("El campo apellido es obligatorio");
        }

        //====================DNI====================
        if(cliente.getDni()==null || !cliente.getDni().matches("\\d{8}")) {
            return ResponseEntity.badRequest().body("El DNI debe tener 8 digitos y ser solo numeros.");
        }
        //====================DNI====================

        //====================Telefono====================
        if (cliente.getTelefono()==null || !cliente.getTelefono().matches("9\\d{8}")) {
            return ResponseEntity.badRequest().body("El teléfono debe tener 9 dígitos y empezar con 9.");
        }
        //====================Telefono====================

        return ResponseEntity.ok(clienteService.crearCliente(cliente));
    }
}
