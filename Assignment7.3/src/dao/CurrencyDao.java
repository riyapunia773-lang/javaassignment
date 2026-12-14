package dao;

import datasource.JpaConnection;
import entity.Currency;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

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
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            em.persist(currency);

            transaction.commit();

        } catch (Exception e) {

            if (transaction.isActive()) {
                transaction.rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }
}