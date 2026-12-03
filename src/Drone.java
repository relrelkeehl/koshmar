public class Drone extends Vehicle implements ITrackable {
    private int batteryLevel;
    private double latitude;
    private double longitude;
    private double altitude;

    public Drone(String id, int batteryLevel) {
        super(id, 5);
        this.batteryLevel = batteryLevel;
    }

    public int getBatteryLevel() { return batteryLevel; }

    @Override
    public void move() {
        batteryLevel -= 5;
        latitude += 0.5;
        longitude += 0.5;
        altitude += 10;
        System.out.println("дрон " + getId() + " летит по воздуху, заряд батареи: " + batteryLevel + "%");
    }

    @Override
    public String getCurrentCoordinates() {
        return "lat=" + latitude + ", lon=" + longitude + ", alt=" + altitude;
    }

    @Override
    public void sendStatusUpdate() {
        System.out.println("Дрон " + getId() + " в полёте: " + getCurrentCoordinates());
    }
}