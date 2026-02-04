import java.util.ArrayList;

public class Narrator extends LivingEntity {
    private boolean isPuzzeld;
    private boolean isCompletelyConfused;
    private ArrayList<Evidence> evidenceLog;
    private final static double PUZZLED_CHANCE = 0.3;

    public Narrator(int id, String name, String location, boolean isAlive, int age) {
        super(id, name, isAlive, age);
        this.evidenceLog = new ArrayList<>();
    }

    public void look(AncientOrganism creature) {
            System.out.println("Рассказчик смотрит на древнюю тварь (крыло: " + creature.hasWing() + 
                             ", симметрия: " + creature.getSymmetryType() + 
                             ", статус: " + creature.getEvolutionaryStatus() + ")");
    }

    public void think() throws PuzzledException {
        System.out.println("Рассказчик думает");
    }

    public void think(AncientOrganism organism) throws PuzzledException {
        System.out.println("Рассказчик думает");
        if (organism.hasWing() && 
            organism.getSymmetryType() == SymmetryType.RADIAL && 
            organism.getEvolutionaryStatus() == EvolutionaryStatus.AT_EVOLUTION_ORIGINS) {
            double chance = Math.random();
            if (chance < PUZZLED_CHANCE) {
                isPuzzeld = true;
                throw new PuzzledException();
            }
        }
    }

    public void formHypothesis(ElderThingsMyth myth) {
        System.out.println("Рассказчик формирует гипотезу, связывая Миф о старцах с Древней Морской звездой");
        if (myth.getScientificPrototype() != null) {
            System.out.println("[Состояние: Миф связан с прототипом: " + myth.getScientificPrototype().getEvolutionaryStatus() + "]");
        }
    }

    public void recallCthulhu() {
        System.out.println("Рассказчик вспоминает культ Ктулху");
        isCompletelyConfused = true;
        System.out.println("[Состояние: isCompletelyConfused = " + isCompletelyConfused + "]");
    }

    public void addEvidence(Evidence evidence) {
        evidenceLog.add(evidence);
    }

    public ArrayList<Evidence> getEvidenceLog() {
        return evidenceLog;
    }
}

