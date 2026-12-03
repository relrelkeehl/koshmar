public class Car extends Vehicle {
    private int passengerCount;
    private String model;
    private int speed;

    public Car(String id, String model, int passengerCount, int speed) {
        super(id, 500);
        this.model = model;
        this.passengerCount = passengerCount;
        this.speed = speed;
    }

    public int getPassengerCount() { return passengerCount; }
    public String getModel() { return model; }
    public int getSpeed() { return speed; }

    @Override
    public void move() {
        System.out.println("машина " + model + " [" + getId() + "] едет по дороге со скоростью " + speed + " км/ч");
    }
}