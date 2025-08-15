package com.espe.dao;

import com.espe.model.JPAUtil;
import com.espe.model.Proveedor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class ProveedorDAOImpl implements IProveedorDAO {

    @Override
    public void crear(Proveedor p) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(p);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public Proveedor obtenerPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            return em.find(Proveedor.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Proveedor> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            TypedQuery<Proveedor> q = em.createQuery(
                    "SELECT p FROM Proveedor p ORDER BY p.id DESC", Proveedor.class);
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public void actualizar(Proveedor p) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(p);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    @Override
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();
            Proveedor ref = em.find(Proveedor.class, id);
            if (ref != null) em.remove(ref);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
