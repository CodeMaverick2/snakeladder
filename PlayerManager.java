import java.util.List;

public class PlayerManager {
    private final List<Player> players;
    private int currentPlayerIndex;
    
    public PlayerManager(List<Player> players) {
        this.players = players;
        this.currentPlayerIndex = 0;
    }
    
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }
    
    public void switchToNextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }
    
    public int getPlayerCount() {
        return players.size();
    }
    
    public List<Player> getAllPlayers() {
        return players;
    }
}
