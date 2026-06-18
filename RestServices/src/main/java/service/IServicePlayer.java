package service;

import domain.Player;

public interface IServicePlayer extends Service<Long, Player>{

    Player login(String nume);
}
