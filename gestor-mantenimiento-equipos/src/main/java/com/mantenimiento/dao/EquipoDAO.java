package com.mantenimiento.dao;

import java.util.List;

import com.mantenimiento.modelo.Equipo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class EquipoDAO {

    private final EntityManager em;

    public EquipoDAO(EntityManager em) {
        this.em = em;
    }

    public void guardar(Equipo equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser null");
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (equipo.getId() == null) {
                em.persist(equipo);
            } else {
                em.merge(equipo);
            }
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        }
    }

    public Equipo buscarPorId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }
        return em.find(Equipo.class, id);
    }
    public Equipo buscarPorCodigo(String codigo) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código no puede estar vacío");
        }
        List<Equipo> resultados = em.createQuery(
                        "SELECT e FROM Equipo e WHERE e.codigo = :codigo", Equipo.class)
                .setParameter("codigo", codigo)
                .getResultList();
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    public List<Equipo> listarTodos() {
        return em.createQuery("SELECT e FROM Equipo e ORDER BY e.id", Equipo.class)
                .getResultList();
    }

    public void actualizar(Equipo equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser null");
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(equipo);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        }
    }

    public void eliminar(Equipo equipo) {
        if (equipo == null || equipo.getId() == null) {
            return;
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Equipo actual = em.find(Equipo.class, equipo.getId());
            if (actual != null) {
                em.remove(actual);
            }
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        }
    }
}