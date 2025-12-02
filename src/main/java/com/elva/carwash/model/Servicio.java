package com.elva.carwash.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "servicio")
public class Servicio {

    // ===== Estados =====
    public static final String ESTADO_PENDIENTE = "PENDIENTE";
    public static final String ESTADO_PROCESO   = "PROCESO";
    public static final String ESTADO_TERMINADO = "TERMINADO";

    // ===== Tipos =====
    public static final String AUTO = "auto";
    public static final String CAMIONETA_MEDIANA = "camioneta_mediana";
    public static final String CAMIONETA_GRANDE  = "camioneta_grande";
    public static final String VAN = "van";

    // ===== Servicio =====
    public static final String FAST = "fast";
    public static final String EJECUTIVO = "ejecutivo";
    public static final String PREMIUN = "premiun";
    public static final String GOLD = "gold";

    private static final Set<String> VEHICULOS_VALIDOS =
            Set.of(AUTO, CAMIONETA_MEDIANA, CAMIONETA_GRANDE, VAN);

    private static final Set<String> SERVICIOS_VALIDOS =
            Set.of(FAST, EJECUTIVO, PREMIUN, GOLD);

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relación con carro
    @ManyToOne(optional = false)
    @JoinColumn(name = "carro_id", nullable = false)
    @JsonIgnoreProperties({
            "cliente",
            "interiorLimpieza",
            "exteriorLimpieza"
    })
    private Carro carro;

    @Column(name = "tipo_vehiculo", nullable = false)
    private String tipoVehiculo;

    @Column(name = "tipo_servicio", nullable = false)
    private String tipoServicio;

    @Column(nullable = false)
    private Double precio;

    @Column(name = "fecha_entrada", nullable = false)
    private LocalDateTime fechaEntrada;

    @Column(nullable = false)
    private String estado;

    //=====estado automatico de estado pendiente al crear carro=====
    @PrePersist
    private void inicializar() {
        validar();
        this.fechaEntrada = LocalDateTime.now();
        this.estado = ESTADO_PENDIENTE;
    }
    //=================================================================

    //=====validaciones del vehivulo y servicio=====
    private void validar() {

        if (!VEHICULOS_VALIDOS.contains(this.tipoVehiculo)) {
            throw new IllegalArgumentException("Tipo de vehículo inválido");
        }

        if (!SERVICIOS_VALIDOS.contains(this.tipoServicio)) {
            throw new IllegalArgumentException("Tipo de servicio inválido");
        }
    }
    //========================================================================

    //=================controlar estados=======
    public void pasarAProceso() {
        if (!ESTADO_PENDIENTE.equals(this.estado)) {
            throw new IllegalStateException("Solo puede pasar a PROCESO desde PENDIENTE");
        }
        this.estado = ESTADO_PROCESO;
    }

    public void terminar() {
        if (!ESTADO_PROCESO.equals(this.estado)) {
            throw new IllegalStateException("Solo puede terminarse desde PROCESO");
        }
        this.estado = ESTADO_TERMINADO;
    }
    //==============================================

    public Servicio() {}


    public Integer getId() {
        return id;
    }

    public Carro getCarro() {
        return carro;
    }

    public void setCarro(Carro carro) {
        this.carro = carro;
    }

    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo.toLowerCase();
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio.toLowerCase();
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public LocalDateTime getFechaEntrada() {
        return fechaEntrada;
    }

    public String getEstado() {
        return estado;
    }
}