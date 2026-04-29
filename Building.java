public class Building implements CarbonFootprint {
    private double squareMeters;
    private String fuelType;

    public Building(double squareMeters, String fuelType) {
        this.squareMeters = squareMeters;
        this.fuelType = fuelType;
    }

    public double getCarbonFootprint() {
        return squareMeters * 0.45;
    }

    public String toString() {
        return "Building | Square Meters: " + squareMeters +
               " | Fuel Type: " + fuelType;
    }
}