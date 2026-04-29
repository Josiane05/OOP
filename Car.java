public class Car implements CarbonFootprint {
    private double distanceDrivenKm;
    private double fuelEfficiency;

    public Car(double distanceDrivenKm, double fuelEfficiency) {
        this.distanceDrivenKm = distanceDrivenKm;
        this.fuelEfficiency = fuelEfficiency;
    }

    public double getCarbonFootprint() {
        return distanceDrivenKm / fuelEfficiency * 2.31;
    }

    public String toString() {
        return "Car | Distance Driven: " + distanceDrivenKm +
               "km | Fuel Efficiency: " + fuelEfficiency + "km/l";
    }
}