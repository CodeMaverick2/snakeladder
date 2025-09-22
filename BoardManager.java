
public class BoardManager {
    private final BoardData boardData;
    private final EntityManager entityManager;
    
    public BoardManager(BoardData boardData, EntityManager entityManager) {
        this.boardData = boardData;
        this.entityManager = entityManager;
    }
    
    public void movePlayer(Player player, int diceValue) {
        int newPosition = player.getPosition() + diceValue;
        
        if (newPosition > boardData.getSize()) {
            System.out.println("Cannot move beyond board size. Staying at position " + player.getPosition());
            return;
        }
        
        player.setPosition(newPosition);
        System.out.println("Moved to position: " + newPosition);
        
        // Check for entity effects
        entityManager.applyEntityEffect(player, newPosition);
    }
    
    public int getBoardSize() {
        return boardData.getSize();
    }
    
    public void addEntity(int position, Transport transport) {
        entityManager.addEntity(position, transport);
    }
    
    public Transport getEntityAt(int position) {
        return entityManager.getEntityAt(position);
    }
}
