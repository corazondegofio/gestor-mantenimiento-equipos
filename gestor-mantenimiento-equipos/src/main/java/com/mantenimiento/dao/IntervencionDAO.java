package com.mantenimiento.dao;

import java.util.Collections;
import java.util.List;

import com.mantenimiento.modelo.Intervencion;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class IntervencionDAO {

    private final EntityManager em;

    public IntervencionDAO(EntityManager em) {
        this.em = em;
    }

    public void guardar(Intervencion intervencion) {
        if (intervencion == null) {
            throw new IllegalArgumentException("La intervención no puede ser null");
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (intervencion.getId() == null) {
                em.persist(intervencion);
            } else {
                em.merge(intervencion);
            }
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    public Intervencion buscarPorId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }
        return em.find(Intervencion.class, id);
    }

    public List<Intervencion> listarTodos() {
        return em.createQuery("SELECT i FROM Intervencion i ORDER BY i.id DESC", Intervencion.class)
                .getResultList();
    }

    public List<Intervencion> listarPorEquipo(Long equipoId) {
        if (equipoId == null) {
            return Collections.emptyList();
        }
        return em.createQuery(
                        "SELECT i FROM Intervencion i WHERE i.equipo.id = :equipoId ORDER BY i.id DESC",
                        Intervencion.class)
                .setParameter("equipoId", equipoId)
                .getResultList();
    }

    public void actualizar(Intervencion intervencion) {
        if (intervencion == null) {
            throw new IllegalArgumentException("La intervención no puede ser null");
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(intervencion);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw ex;
        }
    }

    public void eliminar(Intervencion intervencion) {
        if (intervencion == null || intervencion.getId() == null) {
            return;
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Intervencion actual = em.find(Intervencion.class, intervencion.getId());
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