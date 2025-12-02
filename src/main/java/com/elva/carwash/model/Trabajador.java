package com.elva.carwash.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "trabajador")
public class Trabajador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = false, length = 8)
    private String dni;

    //=====Esto sirve para que limpieza sea un enum y que se pueda escribir con mayusculas o minusculas=====
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Limpieza limpieza;

    @OneToMany(mappedBy = "interiorLimpieza")
    private List<Carro> carrosLimpiezaInterior;

    @OneToMany(mappedBy = "exteriorLimpieza")
    private List<Carro> carrosLimpiezaExterior;

    public enum Limpieza {
        INTERIOR,
        EXTERIOR
    }
    //=====================================================================================================





    public Trabajador() {}

    public Trabajador(Integer id, String nombre, String apellido, String dni, Limpieza limpieza) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.limpieza = limpieza;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Limpieza getLimpieza() {
        return limpieza;
    }

    public void setLimpieza(Limpieza limpieza) {
        this.limpieza = limpieza;
    }
}
