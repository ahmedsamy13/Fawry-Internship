public interface TrafficRule {
    String getRuleName();
    String check(RadarObservation obs);
    int getFee();
}

class SpeedRule implements TrafficRule {
    private String carType;
    private int maxSpeed;
    private int fee;

    public SpeedRule(String carType, int maxSpeed, int fee) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    public String getRuleName() {
        return carType + " Speed Rule";
    }

    public int getFee() {
        return fee;
    }

    public String check(RadarObservation obs) {
        if (obs.carType.equalsIgnoreCase(carType) && obs.speed > maxSpeed) {
            return "speed of " + obs.speed + " exceeded max allowed " + maxSpeed;
        }
        return null;
    }
}

class SeatbeltRule implements TrafficRule {
    private int fee;

    public SeatbeltRule(int fee) {
        this.fee = fee;
    }

    public String getRuleName() {
        return "Seatbelt Rule";
    }

    public int getFee() {
        return fee;
    }

    public String check(RadarObservation obs) {
        if (!obs.seatbeltFastened) {
            return "Seatbelt not fastned";
        }
        return null;
    }
}
