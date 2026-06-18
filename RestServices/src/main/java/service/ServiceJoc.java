package service;

import notification.GameNotificationService;
import org.springframework.stereotype.Service;
import repository.IRepositoryAlegere;
import repository.IRepositoryConfiguratie;
import repository.IRepositoryJoc;
import repository.IRepositoryPlayer;
@Service
public class ServiceJoc {

    private final IRepositoryJoc repositoryJoc;
    private final IRepositoryPlayer repositoryPlayer;
    private final IRepositoryConfiguratie repositoryConfiguratie;
    private final IRepositoryAlegere repositoryAlegere;
    private final GameNotificationService notificationService;

    public ServiceJoc(IRepositoryJoc repositoryJoc,IRepositoryPlayer repositoryPlayer,IRepositoryConfiguratie repositoryConfiguratie,IRepositoryAlegere repositoryAlegere,GameNotificationService notificationService){
        this.repositoryJoc = repositoryJoc;
        this.repositoryPlayer = repositoryPlayer;
        this.repositoryConfiguratie = repositoryConfiguratie;
        this.repositoryAlegere = repositoryAlegere;
        this.notificationService = notificationService;
    }
}
