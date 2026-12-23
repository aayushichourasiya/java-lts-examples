import java.util.List;

record Parcel(String id, String city, double weight) {}

sealed interface Delivery permits Standard, Express, Pickup {}
record Standard(Parcel parcel) implements Delivery {}
record Express(Parcel parcel, int hours) implements Delivery {}
record Pickup(Parcel parcel, String store) implements Delivery {}

public class ShippingApp {

    static double cost(Delivery d) {
        return switch (d) {
            case Standard s -> 40 + s.parcel().weight() * 10;
            case Express(Parcel p, int hours) when hours <= 12 -> 150 + p.weight() * 15;
            case Express(Parcel p, int hours) -> 90 + p.weight() * 15;
            case Pickup p -> 0;
        };
    }

    public static void main(String[] args) {
        var deliveries = List.of(
                new Standard(new Parcel("P1", "Pune", 2.0)),
                new Express(new Parcel("P2", "Indore", 5.5), 24),
                new Pickup(new Parcel("P3", "Pune", 1.0), "FC Road"));

        var total = deliveries.stream()
                .mapToDouble(ShippingApp::cost)
                .sum();

        System.out.println("""
                Parcels: %d
                Total: %.2f
                """.formatted(deliveries.size(), total));
    }
}
