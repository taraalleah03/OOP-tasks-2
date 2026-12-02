package dao;

import datasource.MariaDbJpaConnection;
import entity.Currency;

import jakarta.persistence.EntityManager;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    public List<Currency> findAll() {
        try {
            EntityManager em = MariaDbJpaConnection.getInstance();
            return em.createQuery("select c from Currency c", Currency.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<Currency>();
        }
    }

    public double getExchangeRate(String shortName) {
        try {
            EntityManager em = MariaDbJpaConnection.getInstance();
            List<Currency> result = em.createQuery(
                            "select c from Currency c where c.shortName = :name", Currency.class)
                    .setParameter("name", shortName)
                    .getResultList();
            if (result.size() == 1) {
                return result.get(0).getToUSD();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public void persist(Currency currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }

    public Currency findByShortName(String shortName) {
        try {
            EntityManager em = MariaDbJpaConnection.getInstance();
            List<Currency> result = em.createQuery(
                            "select c from Currency c where c.shortName = :name", Currency.class)
                    .setParameter("name", shortName).getResultList();
            if (result.size() == 1) {
                return result.get(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
