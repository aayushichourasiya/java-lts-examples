import java.util.List;
import java.util.stream.Collectors;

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

    public static void main(String[] args) {
        var parcels = List.of(
                new Parcel("P1", "Pune", 2.0),
                new Parcel("P2", "Indore", 5.5),
                new Parcel("P3", "Pune", 1.0));

        var input = "P1\n  \nP3\n";
        var ids = input.lines()
                .filter(line -> !line.isBlank())
                .collect(Collectors.toList());

        System.out.println("Parcels: " + parcels.size());
        System.out.println(ids);
    }
}
