package com.elva.carwash.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "carro")
public class Carro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 7)
    private String placa;

    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private String modelo;

    private int anio;

    private String color;


    @ManyToOne
    @JoinColumn(name = "cliente_id")
    @JsonIgnore
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "interior_limpieza_id")
    @JsonIgnore
    private Trabajador interiorLimpieza;

    @ManyToOne
    @JoinColumn(name = "exterior_limpieza_id")
    @JsonIgnore
    private Trabajador exteriorLimpieza;

    public Carro(){

    }

    public Carro(Integer id, String placa, String marca, String modelo, int anio, String color, Cliente cliente) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.cliente = cliente;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Trabajador getInteriorLimpieza() {
        return interiorLimpieza;
    }

    public void setInteriorLimpieza(Trabajador interiorLimpieza) {
        this.interiorLimpieza = interiorLimpieza;
    }

    public Trabajador getExteriorLimpieza() {
        return exteriorLimpieza;
    }

    public void setExteriorLimpieza(Trabajador exteriorLimpieza) {
        this.exteriorLimpieza = exteriorLimpieza;
    }
}
