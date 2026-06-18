package websockets;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChatWebSocketHandler  extends TextWebSocketHandler {

    private static List<WebSocketSession> sessions = new CopyOnWriteArrayList<>();

    public ChatWebSocketHandler(){
        System.out.println("Constructing new ChatWebsocketHandler");
    }

    @Override
    public void afterConnectionEstablished(WebSocketSession session)  {
        System.out.println("New websocket session established"+session.getId());
        sessions.add(session);

        if (sessions.size() == 3) {
            System.out.println("3 players connected");

            // TODO: Aici apelezi Service-ul tău ca să generezi primul cuvânt
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status)  {
        System.out.println("removing websocket session"+session.getId());
        sessions.remove(session);
    }

    public void notifyAllPlayers(Object notification) {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            String result = objectMapper.writeValueAsString(notification);
            System.out.println("WebSocket sending notification " + result);

            for (WebSocketSession webSocketSession : sessions) {
                try {
                    if (webSocketSession.isOpen()) {
                        webSocketSession.sendMessage(new TextMessage(result));
                    }
                } catch (IOException e) {
                    System.err.println("error sending message to websocket " + e);
                }
            }
        } catch (JsonProcessingException e) {
            System.err.println("error writing notification object " + e);
        }
    }
}
