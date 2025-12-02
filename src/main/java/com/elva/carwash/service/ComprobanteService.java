package com.elva.carwash.service;

import com.elva.carwash.dto.CrearComprobanteDTO;
import com.elva.carwash.model.Comprobante;
import com.elva.carwash.model.Servicio;
import com.elva.carwash.repository.ComprobanteRepository;
import com.elva.carwash.repository.ServicioRepository;
import org.springframework.stereotype.Service;

@Service
public class ComprobanteService {

    private final ComprobanteRepository comprobanteRepository;
    private final ServicioRepository servicioRepository;

    public ComprobanteService(ComprobanteRepository comprobanteRepository,
                              ServicioRepository servicioRepository) {
        this.comprobanteRepository = comprobanteRepository;
        this.servicioRepository = servicioRepository;
    }

    public Comprobante crearComprobante(CrearComprobanteDTO dto) {

        Servicio servicio = servicioRepository.findById(dto.getIdServicio())
                .orElseThrow(() -> new RuntimeException("Servicio no encontrado"));

        if (!Servicio.ESTADO_TERMINADO.equals(servicio.getEstado())) {
            throw new IllegalStateException("El servicio aún no está terminado");
        }

        if (comprobanteRepository.findByServicioId(servicio.getId()).isPresent()) {
            throw new IllegalStateException("El servicio ya tiene comprobante");
        }

        Comprobante comprobante = new Comprobante();
        comprobante.setServicio(servicio);
        comprobante.setTipo(dto.getTipo());
        comprobante.setMetodoPago(dto.getMetodoPago());
        comprobante.setTotal(servicio.getPrecio());
        comprobante.setMontoPagado(dto.getMontoPagado());

        // FACTURA → validar RUC
        if (Comprobante.FACTURA.equalsIgnoreCase(dto.getTipo())) {

            if (dto.getRuc() == null || !dto.getRuc().matches("\\d{11}")) {
                throw new IllegalArgumentException("RUC inválido");
            }

            //Aquí se puede hacer una integracion con sunat
            //pero no alcanza el tiempo, para la proxima sera profesor
            //hasta el proximo año
            comprobante.setRuc(dto.getRuc());
            comprobante.setRazonSocial("RAZÓN SOCIAL DEMO");
            comprobante.setDireccionFiscal("DIRECCIÓN FISCAL DEMO");
        }

        comprobante.calcularVuelto();
        return comprobanteRepository.save(comprobante);
    }

    public Comprobante obtenerPorServicio(Integer idServicio) {
        return comprobanteRepository.findByServicioId(idServicio)
                .orElseThrow(() -> new RuntimeException("El servicio no tiene comprobante"));
    }
}
