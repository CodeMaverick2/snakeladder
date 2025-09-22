
public class GameOrchestrator {
    private final PlayerManager playerManager;
    private final BoardManager boardManager;
    private final GameState gameState;
    private final Dice dice;
    private final WinningStrategy winningStrategy;
    private final KillingStrategy killingStrategy;
    
    public GameOrchestrator(PlayerManager playerManager, BoardManager boardManager, 
                           GameState gameState, Dice dice, WinningStrategy winningStrategy, 
                           KillingStrategy killingStrategy) {
        this.playerManager = playerManager;
        this.boardManager = boardManager;
        this.gameState = gameState;
        this.dice = dice;
        this.winningStrategy = winningStrategy;
        this.killingStrategy = killingStrategy;
    }
    
    public void playGame() {
        System.out.println("=== Snake and Ladder Game Started ===");
        System.out.println("Board size: " + boardManager.getBoardSize());
        System.out.println("Players: " + playerManager.getPlayerCount());
        
        while (!gameState.isGameOver()) {
            Player currentPlayer = playerManager.getCurrentPlayer();
            System.out.println("\n" + currentPlayer.getName() + "'s turn. Current position: " + currentPlayer.getPosition());
            
            // Roll dice
            int diceValue = dice.roll();
            System.out.println("Dice rolled: " + diceValue);
            
            // Move player
            boardManager.movePlayer(currentPlayer, diceValue);
            
            // Apply killing strategy (special effects, penalties, etc.)
            killingStrategy.applyStrategy();
            
            // Check win condition
            if (winningStrategy.hasWon(currentPlayer.getPosition(), boardManager.getBoardSize())) {
                System.out.println("🎉 " + currentPlayer.getName() + " wins the game!");
                gameState.setGameOver(true);
            }
            
            // Switch to next player
            playerManager.switchToNextPlayer();
        }
        
        System.out.println("\n=== Game Over ===");
    }
    
    public BoardManager getBoardManager() {
        return boardManager;
    }
}
