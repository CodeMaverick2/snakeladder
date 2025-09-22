import java.util.Arrays;
import java.util.List;

public class SnakeLadderMain {
    public static void main(String[] args) {
        // Create players
        List<Player> players = Arrays.asList(
            new HumanPlayer("Tejas"),
            new HumanPlayer("Rushil")
        );
        
        // Create game using factory
        GameOrchestrator game = GameFactory.createGame(players, 100);
        
        // Setup board with snakes and ladders
        GameFactory.setupDefaultBoard(game.getBoardManager());
        
        // Start the game
        game.playGame();
    }
}
