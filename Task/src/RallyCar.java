class RallyCar extends RaceCar {
    private String terrainType;

    public RallyCar(String model, String team, double baseSpeed, String terrainType) {
        super(model, team, baseSpeed);
        this.terrainType = terrainType;
    }

  
}

