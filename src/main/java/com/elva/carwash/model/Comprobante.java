package com.elva.carwash.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "comprobante")
public class Comprobante {

    //=======Tipo de comprobante===============================
    public static final String BOLETA = "BOLETA";
    public static final String FACTURA = "FACTURA";
    //======================================================

    //=============los metodos de pago===================
    public static final String EFECTIVO = "EFECTIVO";
    public static final String TARJETA = "TARJETA";
    //======================================================

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Un comprobante pertenece a un servicio
    @OneToOne(optional = false)
    @JoinColumn(name = "servicio_id", nullable = false, unique = true)
    private Servicio servicio;

    @Column(nullable = false)
    private String tipo; // aqui se ve el tipo si es boleta o factura

    //==============opcion cuando solo es factura=================
    private String ruc;
    private String razonSocial;
    private String direccionFiscal;
    //======================================================

    @Column(nullable = false)
    private String metodoPago; //si es efectivo o tarjeta

    @Column(nullable = false)
    private Double total;

    @Column(nullable = false)
    private Double montoPagado;

    private Double vuelto;

    @Column(nullable = false)
    private LocalDateTime fechaEmision;

    @PrePersist
    private void init() {
        this.fechaEmision = LocalDateTime.now();
    }

    public void calcularVuelto() {
        if (montoPagado < total) {
            throw new IllegalArgumentException("El monto pagado no puede ser menor al total");
        }
        this.vuelto = montoPagado - total;
    }


    public Integer getId() {
        return id;
    }

    public Servicio getServicio() {
        return servicio;
    }

    public void setServicio(Servicio servicio) {
        this.servicio = servicio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo.toUpperCase();
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getDireccionFiscal() {
        return direccionFiscal;
    }

    public void setDireccionFiscal(String direccionFiscal) {
        this.direccionFiscal = direccionFiscal;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago.toUpperCase();
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Double getMontoPagado() {
        return montoPagado;
    }

    public void setMontoPagado(Double montoPagado) {
        this.montoPagado = montoPagado;
    }

    public Double getVuelto() {
        return vuelto;
    }

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }
}
