abstract class RaceCar {
    protected String model;
    protected String team;
    protected double baseSpeed; // in km/h

    public RaceCar(String model, String team, double baseSpeed) {
        this.model = model;
        this.team = team;
        this.baseSpeed = baseSpeed;
    }

    // Abstract method to display details
    public abstract void displayDetails();

    // Concrete method to compute lap time based on track length
    public double computeLapTime(double trackLengthKm) {
        return trackLengthKm / baseSpeed * 60; // returns time in minutes
    }
}

