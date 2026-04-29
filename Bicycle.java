public class Bicycle implements CarbonFootprint {
    private double distanceDrivenKm;

    public Bicycle(double distanceDrivenKm) {
        this.distanceDrivenKm = distanceDrivenKm;
    }

    public double getCarbonFootprint() {
        return distanceDrivenKm * 0.021;
    }

    public String toString() {
        return "Bicycle | Distance Driven: " + distanceDrivenKm + "km";
    }
}