import java.util.*;
import java.util.stream.*;

class Parcel {
    private final String id;
    private final String city;
    private final double weight;

    Parcel(String id, String city, double weight) {
        this.id = id;
        this.city = city;
        this.weight = weight;
    }

    String getId() { return id; }
    String getCity() { return city; }
    double getWeight() { return weight; }
}

public class ShippingApp {

    static double cost(Parcel p) {
        return 40 + p.getWeight() * 10;
    }

    public static void main(String[] args) {
        List<Parcel> parcels = Arrays.asList(
                new Parcel("P1", "Pune", 2.0),
                new Parcel("P2", "Indore", 5.5),
                new Parcel("P3", "Pune", 1.0));

        List<String> puneIds = parcels.stream()
                .filter(p -> p.getCity().equals("Pune"))
                .map(Parcel::getId)
                .collect(Collectors.toList());

        double total = parcels.stream()
                .mapToDouble(ShippingApp::cost)
                .sum();

        Optional<Parcel> heavy = parcels.stream()
                .filter(p -> p.getWeight() > 20)
                .findFirst();

        System.out.println("Pune parcels: " + puneIds);
        System.out.println("Total: " + total);
        System.out.println("Heavy: " + heavy.map(Parcel::getId).orElse("none"));
    }
}
