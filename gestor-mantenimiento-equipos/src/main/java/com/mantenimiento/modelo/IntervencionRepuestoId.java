package com.mantenimiento.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class IntervencionRepuestoId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "intervencion_id")
    private Long intervencionId;

    @Column(name = "repuesto_id")
    private Long repuestoId;

    public IntervencionRepuestoId() {
    }

    public IntervencionRepuestoId(Long intervencionId, Long repuestoId) {
        this.intervencionId = intervencionId;
        this.repuestoId = repuestoId;
    }

    public Long getIntervencionId() {
        return intervencionId;
    }

    public void setIntervencionId(Long intervencionId) {
        this.intervencionId = intervencionId;
    }

    public Long getRepuestoId() {
        return repuestoId;
    }

    public void setRepuestoId(Long repuestoId) {
        this.repuestoId = repuestoId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IntervencionRepuestoId that)) return false;
        return Objects.equals(intervencionId, that.intervencionId)
                && Objects.equals(repuestoId, that.repuestoId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(intervencionId, repuestoId);
    }
}