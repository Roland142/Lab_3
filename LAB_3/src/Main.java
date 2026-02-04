import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Narrator narrator = new Narrator(1, "Рассказчик", "Антарктида", true, 40);
        AncientOrganism ancientCreature = new AncientOrganism(
            1, "Древняя тварь",
            false, 150, 200, 100, true, SymmetryType.RADIAL
        );
        
        Scientist dyer = new Scientist(1, "Дайер", true, 27);
        Scientist peabody = new Scientist(2, "Пэбоди", true, 27);
        
        Necronomicon necronomicon = new Necronomicon(
            1, "Некрономикон", 2000
        );
        
        AncientTropicalSeaStar seaStar = new AncientTropicalSeaStar(
            1, "Древняя тропическая морская звезда", true, 50, 30, 40
        );
        
        ElderThingsMyth elderMyth = new ElderThingsMyth(1, "Миф о старцах");
        elderMyth.setScientificPrototype(seaStar);
        
        
        narrator.look(ancientCreature);
        System.out.println();
        
        ancientCreature.grow();
        System.out.println();
        
        
        try {
            narrator.think(ancientCreature);
        } catch (PuzzledException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
        
        dyer.readNecronomicon(necronomicon);
        System.out.println();
        
        peabody.readNecronomicon(necronomicon);
        System.out.println();
        
        List<Evidence> drawings = new ArrayList<Evidence>();
        drawings.add(new Evidence("Старцы", "Кларк Эштон Смит"));
        drawings.add(new Evidence("Древние существа", "Кларк Эштон Смит"));
        System.out.println("Создаются рисунки");
        System.out.println("[Создано рисунков: " + drawings.size() + "]");
        System.out.println();
        
        for (Evidence drawing : drawings) {
            dyer.look(drawing);
        }
        System.out.println();
        
        for (Evidence drawing : drawings) {
            dyer.addEvidence(drawing, narrator);
        }
        System.out.println();
        
        for (Evidence drawing : drawings) {
            peabody.look(drawing);
        }
        System.out.println();
        
        for (Evidence drawing : drawings) {
            peabody.addEvidence(drawing, narrator);
        }
        System.out.println();
        
        try {
            narrator.think();
        } catch (PuzzledException e) {
            System.out.println(e.getMessage());
        }
        System.out.println();
        
        narrator.formHypothesis(elderMyth);
        System.out.println();
        
        dyer.evaluateHypothesis(elderMyth);
        System.out.println();
        
        peabody.evaluateHypothesis(elderMyth);
        System.out.println();
        
        narrator.recallCthulhu();

    }
}

