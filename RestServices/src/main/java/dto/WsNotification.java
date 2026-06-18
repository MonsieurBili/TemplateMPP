package dto;

public class WsNotification {
    private String type;
    private Long gameId;
    private Integer roundNumber;
    public WsNotification() {
    }
    public WsNotification(String type, Long gameId, Integer roundNumber) {
        this.type = type;
        this.gameId = gameId;
        this.roundNumber = roundNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public Integer getRoundNumber() {
        return roundNumber;
    }

    public void setRoundNumber(Integer roundNumber) {
        this.roundNumber = roundNumber;
    }
// getters + setters
}

