record Parcel(String id, String city, double weight) {}

void main() {
    var parcels = List.of(
            new Parcel("P1", "Pune", 2.0),
            new Parcel("P2", "Indore", 5.5),
            new Parcel("P3", "Pune", 1.0));

    var vans = parcels.stream()
            .map(Parcel::id)
            .gather(Gatherers.windowFixed(2))
            .toList();

    IO.println("Vans: " + vans);
}
