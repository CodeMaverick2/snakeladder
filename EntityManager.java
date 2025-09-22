import java.util.HashMap;
import java.util.Map;

public class EntityManager {
    private final Map<Integer, Transport> entities;
    
    public EntityManager() {
        this.entities = new HashMap<>();
    }
    
    public void addEntity(int position, Transport transport) {
        entities.put(position, transport);
    }
    
    public Transport getEntityAt(int position) {
        return entities.get(position);
    }
    
    public void applyEntityEffect(Player player, int position) {
        Transport entity = getEntityAt(position);
        if (entity != null) {
            entity.applyEffect(player);
        }
    }
    
    public Map<Integer, Transport> getAllEntities() {
        return new HashMap<>(entities);
    }
}
