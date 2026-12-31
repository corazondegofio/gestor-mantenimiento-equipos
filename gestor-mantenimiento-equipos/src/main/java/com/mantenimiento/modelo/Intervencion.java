package com.mantenimiento.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "intervencion")
public class Intervencion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) //fetch = FetchType.LAZY y optional = false: LAZY evita que Hibernate cargue los datos del equipo hasta que realmente llames a getEquipo() y optional = false obliga a que toda intervención tenga un equipo asignado.
    @JoinColumn(name = "equipo_id", nullable = false)
    private Equipo equipo;

    @Column(name = "fecha_inicio", nullable = false)
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;

    @Column(nullable = false, length = 30)
    private String tipo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "coste_mano_obra", nullable = false, precision = 10, scale = 2)
    private BigDecimal costeManoObra = BigDecimal.ZERO;

    public Intervencion() {
    }

    public Intervencion(Equipo equipo, LocalDateTime fechaInicio, String tipo, String descripcion, BigDecimal costeManoObra) {
        this.equipo = equipo;
        this.fechaInicio = fechaInicio;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.costeManoObra = costeManoObra;
    }

    public Long getId() {
        return id;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getCosteManoObra() {
        return costeManoObra;
    }

    public void setCosteManoObra(BigDecimal costeManoObra) {
        this.costeManoObra = costeManoObra;
    }
}