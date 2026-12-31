package com.mantenimiento.modelo;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "intervencion_repuesto")
public class IntervencionRepuesto {

    @EmbeddedId
    private IntervencionRepuestoId id = new IntervencionRepuestoId(); //[ @EmbeddedId ]  ──►  "La PK es este objeto (IntervencionRepuestoId)"


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("intervencionId")
    @JoinColumn(name = "intervencion_id", nullable = false)
    private Intervencion intervencion;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("repuestoId")
    @JoinColumn(name = "repuesto_id", nullable = false)
    private Repuesto repuesto;

    @Column(nullable = false)
    private Integer cantidad = 1;

    @Column(name = "precio_unitario_aplicado", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitarioAplicado = BigDecimal.ZERO;

    public IntervencionRepuesto() {
    }

    public IntervencionRepuesto(Intervencion intervencion, Repuesto repuesto, Integer cantidad, BigDecimal precioUnitarioAplicado) {
        this.intervencion = intervencion;
        this.repuesto = repuesto;
        this.cantidad = cantidad;
        this.precioUnitarioAplicado = precioUnitarioAplicado;
        if (intervencion != null && repuesto != null) {
            this.id = new IntervencionRepuestoId(intervencion.getId(), repuesto.getId());
        }
    }

    public IntervencionRepuestoId getId() {
        return id;
    }

    public Intervencion getIntervencion() {
        return intervencion;
    }

    public void setIntervencion(Intervencion intervencion) {
        this.intervencion = intervencion;
        if (intervencion != null) {
            this.id.setIntervencionId(intervencion.getId());
        }
    }

    public Repuesto getRepuesto() {
        return repuesto;
    }

    public void setRepuesto(Repuesto repuesto) {
        this.repuesto = repuesto;
        if (repuesto != null) {
            this.id.setRepuestoId(repuesto.getId());
        }
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitarioAplicado() {
        return precioUnitarioAplicado;
    }

    public void setPrecioUnitarioAplicado(BigDecimal precioUnitarioAplicado) {
        this.precioUnitarioAplicado = precioUnitarioAplicado;
    }
}