import java.util.ArrayList;

public class Scientist extends LivingEntity implements Actions, Thinking {
    private boolean hasDeepContext = false;
    private ArrayList<Evidence> evidenceLog;

    public Scientist(int id, String name, boolean isAlive, int age) {
        super(id, name, isAlive, age);
        this.evidenceLog = new ArrayList<>();
    }


    public void evaluateHypothesis(ElderThingsMyth myth) {
        hasDeepContext = true;
        System.out.println(getName() + " согласен с рассказчиком");
        System.out.println("[Состояние " + getName() + ": hasDeepContext = " + hasDeepContext + "]");
    }

    public void addEvidence(Evidence evidence, Narrator narrator) {
        narrator.addEvidence(evidence);
        System.out.println(getName() + " добавляет рисунки в основания для гипотезы рассказчику");
        System.out.println("[Состояние рассказчика: количество доказательств = " + narrator.getEvidenceLog().size() + "]");
    }

    public void readNecronomicon(Necronomicon necronomicon) {
        System.out.println(getName() + " читает Некрономикон");
        if (necronomicon.getAgeEstimate() > 1000 && "Некрономикон".equals(necronomicon.getName())) {
            hasDeepContext = true;
            System.out.println("[Состояние " + getName() + ": hasDeepContext = " + hasDeepContext + "]");
        }
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public void look(Object obj) {
        if (obj instanceof Evidence) {
            Evidence evidence = (Evidence) obj;
            System.out.println(getName() + " смотрит на рисунки (тема: " + evidence.theme() + ", художник: " + evidence.artistName() + ")");
        }
    }

    @Override
    public void think() {
        System.out.println(getName() + " думает");
    }
}

