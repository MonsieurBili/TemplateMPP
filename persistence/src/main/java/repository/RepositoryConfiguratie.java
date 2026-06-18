package repository;

import domain.Configuratie;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import util.HibernateUtils;

import java.util.List;
import java.util.Random;

@Repository
public class RepositoryConfiguratie implements IRepositoryConfiguratie {

    private final Random random = new Random();


    @Override
    public Configuratie findOne(Long id) {
        try (Session session = HibernateUtils.getSessionFactory().openSession()) {
            return session.get(Configuratie.class, id);
        }
    }

    @Override
    public List<Configuratie> findAll() {
        try (Session session = HibernateUtils.getSessionFactory().openSession()) {
            return session.createQuery("FROM Configuratie", Configuratie.class).getResultList();
        }
    }

    @Override
    public Configuratie delete(Long id) {
        return null;
    }

    @Override
    public Configuratie update(Configuratie entity) {
        HibernateUtils.getSessionFactory().inTransaction(session -> session.merge(entity));
        return entity;
    }

    @Override
    public Configuratie save(Configuratie entity) {
        HibernateUtils.getSessionFactory().inTransaction(session -> session.persist(entity));
        return entity;
    }
}