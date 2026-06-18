package repository;

import domain.Joc;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import util.HibernateUtils;

import java.util.List;

@Repository
public class RepositoryJoc implements IRepositoryJoc{

    private static final Logger logger = LogManager.getLogger(RepositoryJoc.class);

    @Override
    public Joc findOne(Long id) {
        logger.traceEntry("Finding competition by id {}", id);
        try (Session session = HibernateUtils.getSessionFactory().openSession()) {
            Joc competition = session.get(Joc.class, id);
            return competition;
        }
    }

    @Override
    public List<Joc> findAll() {
        logger.traceEntry("Finding all Jocs");
        try (Session session = HibernateUtils.getSessionFactory().openSession()) {
            List<Joc> competitions = session.createQuery("from Joc", Joc.class).getResultList();
            logger.traceExit(competitions);
            return competitions;
        }
    }

    @Override
    public Joc delete(Long aLong) {
        return null;
    }

    @Override
    public Joc update(Joc entity) {
        logger.traceEntry("Updating joc {}", entity);
        HibernateUtils.getSessionFactory().inTransaction(session -> session.merge(entity));
        logger.info("Updated joc successfully {}", entity);
        return entity;
    }

    @Override
    public Joc save(Joc entity) {
        logger.traceEntry("Saving Joc {}", entity);
        HibernateUtils.getSessionFactory().inTransaction(session -> session.persist(entity));
        logger.info("Saved Joc successfully {}", entity);
        return entity;
    }

}
