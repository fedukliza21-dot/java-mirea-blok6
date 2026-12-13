package praktika24.task2;
public class ChairFactory implements AbstractChairFactory {
    public VictorianChair createVictorianChair() { return new VictorianChair(120); }
    public FunctionalChair createFunctionalChair() { return new FunctionalChair(); }
    public MagicChair createMagicChair() { return new MagicChair(); }
}