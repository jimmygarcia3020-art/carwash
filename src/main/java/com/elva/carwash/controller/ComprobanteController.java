package com.elva.carwash.controller;

import com.elva.carwash.dto.CrearComprobanteDTO;
import com.elva.carwash.model.Comprobante;
import com.elva.carwash.service.ComprobanteService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comprobantes")
public class ComprobanteController {

    private final ComprobanteService comprobanteService;

    public ComprobanteController(ComprobanteService comprobanteService) {
        this.comprobanteService = comprobanteService;
    }

    @PostMapping
    public Comprobante crear(@RequestBody CrearComprobanteDTO dto) {
        return comprobanteService.crearComprobante(dto);
    }

    @GetMapping("/servicio/{idServicio}")
    public Comprobante verComprobantePorServicio(@PathVariable Integer idServicio) {
        return comprobanteService.obtenerPorServicio(idServicio);
    }
}
