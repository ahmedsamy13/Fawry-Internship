public class Main {
    public static void main(String[] args) {
        QuRadar radar = new QuRadar();

        radar.addRule(new SpeedRule("Truck", 60, 500));
        radar.addRule(new SpeedRule("Private", 80, 300));
        radar.addRule(new SeatbeltRule(100));

        radar.processObservation(new RadarObservation("ABC1234", "2024-01-15", "Private", 94, false));
        radar.processObservation(new RadarObservation("XYZ5678", "2024-01-15", "Truck", 75, true));
        radar.processObservation(new RadarObservation("DEF9012", "2024-01-15", "Private", 60, true));

        radar.getAllPossibleFines();
        System.out.println();
        radar.getViolatedRulesWithCount();
    }
}
