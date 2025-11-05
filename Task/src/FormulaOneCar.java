class FormulaOneCar extends RaceCar {
    private int horsepower;

    public FormulaOneCar(String model, String team, double baseSpeed, int horsepower) {
        super(model, team, baseSpeed);
        this.horsepower = horsepower;
    }

    @Override
    public void displayDetails() {
        System.out.println("Formula One Car:");
        System.out.println("Model: " + model);
        System.out.println("Team: " + team);
        System.out.println("Base Speed: " + baseSpeed + " km/h");
        System.out.println("Horsepower: " + horsepower + " HP");
    }
}
