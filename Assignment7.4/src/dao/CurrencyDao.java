package dao;

import datasource.JpaConnection;
import entity.Currency;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

    public List<Currency> findAll() {
        EntityManager em = JpaConnection.getEntityManager();

        try {
            return em.createQuery(
                    "SELECT c FROM Currency c", Currency.class
            ).getResultList();
        } finally {
            em.close();
        }
    }

    public void persist(Currency currency) {
        EntityManager em = JpaConnection.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(currency);
            em.getTransaction().commit();

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;

        } finally {
            em.close();
        }
    }
}