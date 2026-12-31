package com.mantenimiento.dao;

import java.util.List;

import com.mantenimiento.modelo.Repuesto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class RepuestoDAO {

    private final EntityManager em;

    public RepuestoDAO(EntityManager em) {
        this.em = em;
    }

    public void guardar(Repuesto repuesto) {
        if (repuesto == null) { //comprobamos el objeto para evitar error
            throw new IllegalArgumentException("El repuesto no puede ser null");
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            if (repuesto.getId() == null) {
                em.persist(repuesto);
            } else {
                em.merge(repuesto); // al hacer commit hibernate lanza update
            }
            tx.commit();

        } catch (RuntimeException ex) {
            if (tx.isActive()) tx.rollback(); // rolback es para deshacer insert o update en caso de error
            throw ex;
        }
    }

    public Repuesto buscarPorId(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El id no puede ser null");
        }
        return em.find(Repuesto.class, id);
    }

    public List<Repuesto> listarTodos() {
        return em.createQuery("SELECT r FROM Repuesto r ORDER BY r.id", Repuesto.class).getResultList();
    }

    public void actualizar(Repuesto repuesto) {
        if (repuesto == null) {
            throw new IllegalArgumentException("El repuesto no puede ser null");
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(repuesto);
            tx.commit();
        } catch (RuntimeException ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        }

    }

    public void eliminar(Repuesto repuesto) {
        if (repuesto == null || repuesto.getId() == null) {
            return; //Comprobamos si es un repuesto o no tiene id(no estaría en la bd)
        }
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Repuesto actual = em.find(Repuesto.class, repuesto.getId()); //devuelve el repuesto si lo encuentra
            if (actual != null) {  //si es null no lo borra, evitamos un error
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
