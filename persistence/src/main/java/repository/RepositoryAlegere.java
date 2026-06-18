package repository;

import domain.Alegere;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import util.HibernateUtils;

import java.util.List;

@Repository
public class RepositoryAlegere implements IRepositoryAlegere {



    @Override
    public Alegere findOne(Long id) {
        try (Session session = HibernateUtils.getSessionFactory().openSession()) {
            return session.get(Alegere.class, id);
        }
    }

    @Override
    public List<Alegere> findAll() {
        try (Session session = HibernateUtils.getSessionFactory().openSession()) {
            return session.createQuery("FROM Alegere", Alegere.class).getResultList();
        }
    }

    @Override
    public Alegere delete(Long id) {
        return null;
    }

    @Override
    public Alegere update(Alegere entity) {
        HibernateUtils.getSessionFactory().inTransaction(session -> session.merge(entity));
        return entity;
    }

    @Override
    public Alegere save(Alegere entity) {
        HibernateUtils.getSessionFactory().inTransaction(session -> session.persist(entity));
        return entity;
    }
}
