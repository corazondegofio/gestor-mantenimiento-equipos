package com.mantenimiento.dao;

import java.util.Collections;
import java.util.List;

import com.mantenimiento.modelo.IntervencionRepuesto;
import com.mantenimiento.modelo.IntervencionRepuestoId;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class IntervencionRepuestoDAO {

    private final EntityManager em;

    public IntervencionRepuestoDAO(EntityManager em) {
        this.em = em;
    }

    public void guardar(IntervencionRepuesto detalle) {
        if (detalle == null) {
            throw new IllegalArgumentException("El detalle de intervención-repuesto no puede ser null");
        }
        if (detalle.getIntervencion() == null || detalle.getRepuesto() == null) {
            throw new IllegalArgumentException("La intervención y el repuesto son obligatorios");
        }

        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            IntervencionRepuestoId clave = resolverClave(detalle);
            if (clave != null && em.find(IntervencionRepuesto.class, clave) == null && detalle.getId() == null) {
                em.persist(detalle);
            } else {
                em.merge(detalle);
            }
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    public IntervencionRepuesto buscarPorId(IntervencionRepuestoId id) {
        if (id == null || id.getIntervencionId() == null || id.getRepuestoId() == null) {
            throw new IllegalArgumentException("La clave compuesta no puede ser null ni tener ids nulos");
        }
        return em.find(IntervencionRepuesto.class, id);
    }

    public List<IntervencionRepuesto> listarTodos() {
        return em.createQuery(
                        "SELECT ir FROM IntervencionRepuesto ir ORDER BY ir.id.intervencionId DESC, ir.id.repuestoId ASC",
                        IntervencionRepuesto.class)
                .getResultList();
    }

    public List<IntervencionRepuesto> listarPorIntervencion(Long intervencionId) {
        if (intervencionId == null) {
            return Collections.emptyList();
        }
        return em.createQuery(
                        "SELECT ir FROM IntervencionRepuesto ir WHERE ir.intervencion.id = :intervencionId ORDER BY ir.id.repuestoId ASC",
                        IntervencionRepuesto.class)
                .setParameter("intervencionId", intervencionId)
                .getResultList();
    }

    public List<IntervencionRepuesto> listarPorRepuesto(Long repuestoId) {
        if (repuestoId == null) {
            return Collections.emptyList();
        }
        return em.createQuery(
                        "SELECT ir FROM IntervencionRepuesto ir WHERE ir.repuesto.id = :repuestoId ORDER BY ir.id.intervencionId DESC",
                        IntervencionRepuesto.class)
                .setParameter("repuestoId", repuestoId)
                .getResultList();
    }

    public void actualizar(IntervencionRepuesto detalle) {
        if (detalle == null) {
            throw new IllegalArgumentException("El detalle de intervención-repuesto no puede ser null");
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(detalle);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    public void eliminar(IntervencionRepuesto detalle) {
        if (detalle == null) {
            return;
        }
        IntervencionRepuestoId clave = resolverClave(detalle);
        if (clave == null || clave.getIntervencionId() == null || clave.getRepuestoId() == null) {
            return;
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            IntervencionRepuesto actual = em.find(IntervencionRepuesto.class, clave);
            if (actual != null) {
                em.remove(actual);
            }
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    private IntervencionRepuestoId resolverClave(IntervencionRepuesto detalle) {
        if (detalle.getId() != null
                && detalle.getId().getIntervencionId() != null
                && detalle.getId().getRepuestoId() != null) {
            return detalle.getId();
        }
        Long intervencionId = detalle.getIntervencion() != null ? detalle.getIntervencion().getId() : null;
        Long repuestoId = detalle.getRepuesto() != null ? detalle.getRepuesto().getId() : null;
        if (intervencionId == null || repuestoId == null) {
            return null;
        }
        return new IntervencionRepuestoId(intervencionId, repuestoId);
    }
}