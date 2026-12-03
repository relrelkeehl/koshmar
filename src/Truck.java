public class Truck extends Vehicle implements ITrackable {
    private boolean hasTrailer;
    private double latitude;
    private double longitude;

    public Truck(String id, double capacityKg, boolean hasTrailer) {
        super(id, hasTrailer ? capacityKg + 5000 : capacityKg);
        this.hasTrailer = hasTrailer;
    }

    public boolean isHasTrailer() { return hasTrailer; }

    @Override
    public void move() {
        latitude += 1.0;
        longitude += 1.0;
        System.out.println("грузовик " + getId() + " едет по трассе со скоростью 700 км/ч");
    }

    @Override
    public String getCurrentCoordinates() {
        return "lat=" + latitude + ", lon=" + longitude;
    }

    @Override
    public void sendStatusUpdate() {
        System.out.println("грузовик " + getId() + " в пути: " + getCurrentCoordinates());
    }
}