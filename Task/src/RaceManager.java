public class RaceManager {
    public static void main(String[] args) {
        RaceCar car1 = new FormulaOneCar("F1-X", "RedLine", 320.0, 950);
        RaceCar car2 = new RallyCar("RallyStorm", "MudMasters", 180.0, "Gravel");

        RaceCar[] cars = {car1, car2};

        double trackLength = 5.0; // in kilometers

        for (RaceCar car : cars) {
            car.displayDetails();
            double lapTime = car.computeLapTime(trackLength);
            System.out.printf("Estimated Lap Time for %.1f km: %.2f minutes\n\n", trackLength, lapTime);
        }
    }
}


