import java.util.ArrayList;

public class CarbonFootprintTest {
    public static void main(String[] args) {
        ArrayList<CarbonFootprint> list = new ArrayList<CarbonFootprint>();

        list.add(new Building(200, "Natural Gas"));
        list.add(new Car(15000, 12));
        list.add(new Bicycle(500));

        for (CarbonFootprint item : list) {
            System.out.println(item);
            System.out.printf("Carbon Footprint: %.2f kg CO2%n%n", item.getCarbonFootprint());
        }
    }
}