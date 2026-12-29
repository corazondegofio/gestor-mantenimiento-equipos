package com.mantenimiento.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "equipo")
public class Equipo {

    @Id //Marca como clave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) //delega incremento a MariaDB
    private Long id; //long para un entero muy grande que nos da MariaDB

    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    @Column(nullable = false, length = 120)
    private String nombre;

    @Column(length = 120)
    private String ubicacion;

    @Column(nullable = false, length = 30)
    private String estado = "ACTIVO";

    @Column(name = "fecha_alta", nullable = false)
    private LocalDate fechaAlta = LocalDate.now();

    public Equipo() {
    }

    public Equipo(String codigo, String nombre, String ubicacion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
    }

    public Long getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }
}
