import java.util.Random;

public class AncientTropicalSeaStar extends BiologicalEntity {
    public AncientTropicalSeaStar(int id, String name, boolean isExtinct, int weight, int height, int width) {
        super(id, name, isExtinct, weight, height, width);
    }

    @Override
    public EvolutionaryStatus getEvolutionaryStatus() {
        return EvolutionaryStatus.ANCIENT_TROPICAL_SEA_STAR;
    }

    @Override
    public void grow() {
        int currentHeight = getHeight();
        int currentWidth = getWidth();
        int currentWeight = getWeight();
        Random rand = new Random();
        int sizeGrowth = rand.nextInt(12) + 4;
        int weightGrowth = rand.nextInt(9) + 2;
        setHeight(currentHeight + sizeGrowth);
        setWidth(currentWidth + sizeGrowth);
        setWeight(currentWeight + weightGrowth);
        System.out.println(getName() + " растёт. Высота: " + currentHeight + " -> " + getHeight() + ", Ширина: " + currentWidth + " -> " + getWidth() + ", Вес: " + currentWeight + " -> " + getWeight());
    }
}

