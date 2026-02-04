public abstract class BiologicalEntity implements Actions, Thinking {
    private int id;
    private String name;
    private boolean isExtinct;
    private int weight;
    private int height;
    private int width;

    public BiologicalEntity(int id, String name, boolean isExtinct, int weight, int height, int width) {
        this.id = id;
        this.name = name;
        this.isExtinct = isExtinct;
        this.weight = weight;
        this.height = height;
        this.width = width;
    }

    public EvolutionaryStatus getEvolutionaryStatus() {
        if (isExtinct) {
            return EvolutionaryStatus.EXTINCT;
        } else {
            return EvolutionaryStatus.EXISTING;
        }
    }

    public void look(Object obj) {
        System.out.println(name + " смотрит на " + obj);
    }

    public void think() {
        System.out.println(name + " думает...");
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }


    public abstract void grow();

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    protected void setHeight(int height) {
        this.height = height;
    }

    protected void setWeight(int weight) {
        this.weight = weight;
    }

    public int getWidth() {
        return width;
    }

    protected void setWidth(int width) {
        this.width = width;
    }
}

