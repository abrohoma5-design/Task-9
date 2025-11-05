class RallyCar extends RaceCar {
    private String terrainType;

    public RallyCar(String model, String team, double baseSpeed, String terrainType) {
        super(model, team, baseSpeed);
        this.terrainType = terrainType;
    }

    public String getTerrainType() {
        return terrainType;
    }

    @Override
    public void displayDetails() {
        System.out.println("Rally Car:");
        System.out.println("Model: " + model);
        System.out.println("Team: " + team);
        System.out.println("Base Speed: " + baseSpeed + " km/h");
        System.out.println("Terrain Type: " + terrainType);
    }
}

