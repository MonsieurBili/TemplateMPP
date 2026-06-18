package notification;

import dto.WsNotification;
import org.springframework.stereotype.Component;
import websockets.ChatWebSocketHandler;

@Component
public class GameWebSocketNotification implements GameNotificationService {
    private final ChatWebSocketHandler webSocketHandler;

    public GameWebSocketNotification(ChatWebSocketHandler webSocketHandler) {
        this.webSocketHandler = webSocketHandler;
    }

    @Override
    public void gameStarted(Long gameId) {
        webSocketHandler.notifyAllPlayers(new WsNotification(
                "GAME_STARTED",
                gameId,
                null
        ));
    }

    @Override
    public void roundStarted(Long gameId, int roundNumber) {
        webSocketHandler.notifyAllPlayers(new WsNotification(
                "ROUND_STARTED",
                gameId,
                roundNumber
        ));
    }

    @Override
    public void roundFinished(Long gameId, int roundNumber) {
        webSocketHandler.notifyAllPlayers(new WsNotification(
                "ROUND_FINISHED",
                gameId,
                roundNumber
        ));
    }

    @Override
    public void gameFinished(Long gameId) {
        webSocketHandler.notifyAllPlayers(new WsNotification(
                "GAME_FINISHED",
                gameId,
                null
        ));
    }
}
