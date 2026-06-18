package repository;

import domain.Player;

public interface IRepositoryPlayer extends RepositoryCrud<Long, Player> {
    Player findByName(String name);
}