import java.util.Random;

public class JavaRandomNumberGenerator implements RandomNumberGenerator {
    private final Random random;
    
    public JavaRandomNumberGenerator() {
        this.random = new Random();
    }
    
    @Override
    public int nextInt(int bound) {
        return random.nextInt(bound);
    }
}
