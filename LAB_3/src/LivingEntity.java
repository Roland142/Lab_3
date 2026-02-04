public class LivingEntity {
    private int id;
    private String name;
    private boolean isAlive;
    private int age;

    public LivingEntity(int id, String name, boolean isAlive, int age) {
        this.id = id;
        this.name = name;
        this.isAlive = isAlive;
        this.age = age;
    }

    public String getName() {
        return name;
    }


}

