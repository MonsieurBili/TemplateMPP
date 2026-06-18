package service;

import domain.Player;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import repository.IRepositoryPlayer;

@Service
public class ServicePlayer implements IServicePlayer {

    private static final Logger logger = LogManager.getLogger(ServicePlayer.class);
    private IRepositoryPlayer repositoryPlayer;
    public ServicePlayer(IRepositoryPlayer repositoryPlayer) {
        this.repositoryPlayer = repositoryPlayer;
    }

    @Override
    public Player login(String nume) {
        logger.info("Entering login in Service");
        Player player = repositoryPlayer.findByName(nume);
        if (player == null) {
            logger.info("Player not found in Service");
            return null;
        }
        logger.info("Player found in Service");
        return player;
    }


    @Override
    public Player findOne(Long aLong) {
        return null;
    }

    @Override
    public Iterable<Player> findAll() {
        return null;
    }

    @Override
    public Player save(Player entity) {
        return null;
    }

    @Override
    public Player update(Player entity) {
        return null;
    }

    @Override
    public Player delete(Long aLong) {
        return null;
    }
}
