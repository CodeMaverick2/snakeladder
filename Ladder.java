public class Ladder implements Transport {
    private int start;
    private int end;
    
    public Ladder(int start, int end) {
        this.start = start;
        this.end = end;
    }
    
    @Override
    public int getStart() {
        return start;
    }
    
    @Override
    public int getEnd() {
        return end;
    }
    
    @Override
    public void applyEffect(Player player) {
        player.setPosition(getEnd());
        System.out.println("🪜 Ladder! Climbed up to position: " + getEnd());
    }
    
    public void setStart(int start) {
        this.start = start;
    }
    
    public void setEnd(int end) {
        this.end = end;
    }
}
