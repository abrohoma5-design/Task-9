abstract class RaceCar {
    protected String model;
    protected String team;
    protected double baseSpeed; // in km/h

    public RaceCar(String model, String team, double baseSpeed) {
        this.model = model;
        this.team = team;
        this.baseSpeed = baseSpeed;
    }
}

