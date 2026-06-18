package notification;

public interface GameNotificationService {
    void gameStarted(Long gameId);
    void roundStarted(Long gameId, int roundNumber);
    void roundFinished(Long gameId, int roundNumber);
    void gameFinished(Long gameId);
}
