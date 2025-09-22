public class SixSidedDice implements Dice {
    private final RandomNumberGenerator randomNumberGenerator;
    
    public SixSidedDice(RandomNumberGenerator randomNumberGenerator) {
        this.randomNumberGenerator = randomNumberGenerator;
    }
    
    @Override
    public int roll() {
        return randomNumberGenerator.nextInt(6) + 1;
    }
}
