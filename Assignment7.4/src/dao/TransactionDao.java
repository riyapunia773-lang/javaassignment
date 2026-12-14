package dao;

import datasource.JpaConnection;
import entity.Transaction;
import jakarta.persistence.EntityManager;

public class TransactionDao {

    public void persist(Transaction transaction) {

        EntityManager em = JpaConnection.getEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(transaction);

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