package repository;

import domain.Player;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import util.HibernateUtils;

import java.util.List;

@Repository
public class RepositoryPlayer implements IRepositoryPlayer{

    private static final Logger logger = LogManager.getLogger(RepositoryPlayer.class);

    @Override
    public Player findByName(String name) {
        try(Session session = HibernateUtils.getSessionFactory().openSession()) {
            Player userFound =  session.createSelectionQuery("FROM Player where name=:usernameU", Player.class).
                    setParameter("usernameU",name).getSingleResultOrNull();
            logger.info(userFound);
            return userFound;
        }
    }
    @Override
    public Player findOne(Long aLong) {
        try(Session session = HibernateUtils.getSessionFactory().openSession()) {
            return session.get(Player.class, aLong);
        }
    }

    @Override
    public List<Player> findAll() {
        try(Session session = HibernateUtils.getSessionFactory().openSession()) {
            return session.createQuery("FROM Player", Player.class).getResultList();
        }
    }

    @Override
    public Player delete(Long aLong) {
        return null;
    }

    @Override
    public Player update(Player entity) {
        return null;
    }

    @Override
    public Player save(Player entity) {
        HibernateUtils.getSessionFactory().inTransaction(session -> session.persist(entity));
        return entity;
    }
}
