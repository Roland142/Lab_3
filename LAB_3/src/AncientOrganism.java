import java.util.Random;

public class AncientOrganism extends BiologicalEntity {
    private boolean hasWing;
    private final SymmetryType symmetryType;

    public AncientOrganism(int id, String name, boolean isExtinct, int weight, int height, int width, boolean hasWing, SymmetryType symmetryType) {
        super(id, name, isExtinct, weight, height, width);
        this.hasWing = hasWing;
        this.symmetryType = symmetryType;
    }

    @Override
    public EvolutionaryStatus getEvolutionaryStatus() {
        return EvolutionaryStatus.AT_EVOLUTION_ORIGINS;
    }

    public boolean hasWing() {
        return hasWing;
    }

    public SymmetryType getSymmetryType() {
        return symmetryType;
    }


    @Override
    public void grow() {
        int currentHeight = getHeight();
        int currentWeight = getWeight();
        Random rand = new Random();
        int heightGrowth = rand.nextInt(16) + 5;
        int weightGrowth = rand.nextInt(11) + 3;
        setHeight(currentHeight + heightGrowth);
        setWeight(currentWeight + weightGrowth);
        System.out.println("Древняя тварь растёт. Высота: " + currentHeight + " -> " + getHeight() + ", Вес: " + currentWeight + " -> " + getWeight());
    }
}

