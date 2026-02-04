public class Necronomicon{
    private final int id;
    private final String name;
    private final int ageEstimate;

    public Necronomicon(int id, String name, int ageEstimate) {
        this.id = id;
        this.name = name;
        this.ageEstimate = ageEstimate;
    }

    public String getKnowledgeTheme() {
        return "древние мифы о Старцах";
    }

    public String getName() {
        return name;
    }

    public int getAgeEstimate() {
        return ageEstimate;
    }

}

