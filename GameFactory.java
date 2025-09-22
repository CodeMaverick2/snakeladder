import java.util.List;

public class GameFactory {
    
    public static GameOrchestrator createGame(List<Player> players, int boardSize) {
        // Create dependencies
        RandomNumberGenerator randomNumberGenerator = new JavaRandomNumberGenerator();
        Dice dice = new SixSidedDice(randomNumberGenerator);
        WinningStrategy winningStrategy = new DefaultWinningStrategy();
        KillingStrategy killingStrategy = new DefaultKillingStrategy();
        BoardData boardData = new BoardData(boardSize);
        EntityManager entityManager = new EntityManager();
        BoardManager boardManager = new BoardManager(boardData, entityManager);
        PlayerManager playerManager = new PlayerManager(players);
        GameState gameState = new GameState();
        
        // Create game orchestrator
        return new GameOrchestrator(playerManager, boardManager, gameState, dice, winningStrategy, killingStrategy);
    }
    
    public static void setupDefaultBoard(BoardManager boardManager) {
        // Add snakes
        boardManager.addEntity(16, new Snake(16, 6));
        boardManager.addEntity(47, new Snake(47, 26));
        boardManager.addEntity(49, new Snake(49, 11));
        boardManager.addEntity(56, new Snake(56, 53));
        boardManager.addEntity(62, new Snake(62, 19));
        boardManager.addEntity(64, new Snake(64, 60));
        boardManager.addEntity(87, new Snake(87, 24));
        boardManager.addEntity(93, new Snake(93, 73));
        boardManager.addEntity(95, new Snake(95, 75));
        boardManager.addEntity(98, new Snake(98, 78));
        
        // Add ladders
        boardManager.addEntity(1, new Ladder(1, 38));
        boardManager.addEntity(4, new Ladder(4, 14));
        boardManager.addEntity(9, new Ladder(9, 21));
        boardManager.addEntity(21, new Ladder(21, 42));
        boardManager.addEntity(28, new Ladder(28, 84));
        boardManager.addEntity(36, new Ladder(36, 44));
        boardManager.addEntity(51, new Ladder(51, 67));
        boardManager.addEntity(71, new Ladder(71, 91));
        boardManager.addEntity(80, new Ladder(80, 100));
    }
}
