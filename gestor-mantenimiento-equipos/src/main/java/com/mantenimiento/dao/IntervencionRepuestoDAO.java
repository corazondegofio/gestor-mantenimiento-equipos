package com.mantenimiento.dao;

import java.util.Collections;
import java.util.List;

import com.mantenimiento.modelo.IntervencionRepuesto;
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
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (detalle.getId() == null) {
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

    public IntervencionRepuesto buscarPorId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }
        return em.find(IntervencionRepuesto.class, id);
    }

    public List<IntervencionRepuesto> listarTodos() {
        return em.createQuery(
                        "SELECT ir FROM IntervencionRepuesto ir ORDER BY ir.id",
                        IntervencionRepuesto.class)
                .getResultList();
    }

    public List<IntervencionRepuesto> listarPorIntervencion(Long intervencionId) {
        if (intervencionId == null) {
            return Collections.emptyList();
        }
        return em.createQuery(
                        "SELECT ir FROM IntervencionRepuesto ir WHERE ir.intervencion.id = :intervencionId ORDER BY ir.id",
                        IntervencionRepuesto.class)
                .setParameter("intervencionId", intervencionId)
                .getResultList();
    }

    public List<IntervencionRepuesto> listarPorRepuesto(Long repuestoId) {
        if (repuestoId == null) {
            return Collections.emptyList();
        }
        return em.createQuery(
                        "SELECT ir FROM IntervencionRepuesto ir WHERE ir.repuesto.id = :repuestoId ORDER BY ir.id",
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
        if (detalle == null || detalle.getId() == null) {
            return;
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            IntervencionRepuesto actual = em.find(IntervencionRepuesto.class, detalle.getId());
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
}