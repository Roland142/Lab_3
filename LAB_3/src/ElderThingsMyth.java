public class ElderThingsMyth {
    private int id;
    private String name;
    private AncientTropicalSeaStar scientificPrototype;

    public ElderThingsMyth(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setScientificPrototype(AncientTropicalSeaStar prototype) {
        this.scientificPrototype = prototype;
    }

    public AncientTropicalSeaStar getScientificPrototype() {
        return scientificPrototype;
    }

}

