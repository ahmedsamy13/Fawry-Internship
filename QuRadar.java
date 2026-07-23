import java.util.ArrayList;
import java.util.HashMap;

public class QuRadar {
    private ArrayList<TrafficRule> rules = new ArrayList<>();
    private HashMap<String, Integer> finesMap = new HashMap<>();
    private HashMap<String, Integer> ruleCounts = new HashMap<>();

    public void addRule(TrafficRule rule) {
        rules.add(rule);
    }

    public void processObservation(RadarObservation obs) {
        ArrayList<String> violationList = new ArrayList<>();
        int totalAmount = 0;

        for (TrafficRule rule : rules) {
            String violationMsg = rule.check(obs);
            if (violationMsg != null) {
                violationList.add("- " + violationMsg + " : " + rule.getFee() + " EGP");
                totalAmount += rule.getFee();
                ruleCounts.put(rule.getRuleName(), ruleCounts.getOrDefault(rule.getRuleName(), 0) + 1);
            }
        }

        if (totalAmount > 0) {
            System.out.println("Traffic Fine");
            System.out.println("for car " + obs.plateNumber);
            System.out.println("Total amount: " + totalAmount + " EGP");
            System.out.print("Violations: ");
            for (String v : violationList) {
                System.out.print(v + " ");
            }
            System.out.println("\n");

            finesMap.put(obs.plateNumber, finesMap.getOrDefault(obs.plateNumber, 0) + totalAmount);
        }
    }

    public void getAllPossibleFines() {
        System.out.println("=== All Fines ===");
        for (String plate : finesMap.keySet()) {
            System.out.println("Plate: " + plate + " - Total: " + finesMap.get(plate) + " EGP");
        }
    }

    public void getViolatedRulesWithCount() {
        System.out.println("=== Violated Rules Count ===");
        for (String ruleName : ruleCounts.keySet()) {
            System.out.println(ruleName + " : " + ruleCounts.get(ruleName) + " times");
        }
    }
}
