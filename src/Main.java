import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Truck truck = new Truck("T1", 2000, true);
        Drone drone = new Drone("D1", 100);

        StandardBox fish = new StandardBox("1", "рыба", 1000);
        FragileItem beer = new FragileItem("2", "пиво", 266545, true);
        RefrigeratedContainer ball = new RefrigeratedContainer("3", "футбольный мячик", 100000, -10);

        List<String> carNames = List.of("приора", "тележка магазинная", "ковер");
        List<Integer> speeds = List.of(180, 15, 2000);

        List<Vehicle> fleet = new ArrayList<>();
        for (int i = 0; i < carNames.size(); i++) {
            String model = carNames.get(i);
            int speed = speeds.get(i);
            Car c = new Car("C" + (i + 1), model, speed, 534543536);
            c.load(50);
            fleet.add(c);
        }

        truck.load(fish.getWeight());
        truck.load(beer.getWeight());
        drone.load(ball.getWeight());

        fleet.add(truck);
        fleet.add(drone);

        FleetManager manager = new FleetManager();
        manager.startDelivery(fleet);

        List<ITrackable> trackables = new ArrayList<>();
        trackables.add(truck);
        trackables.add(drone);

        LogisticsCenter center = new LogisticsCenter();
        center.dispatch(trackables);
        center.monitorFleet(trackables);

        Warehouse<StandardBox> boxWarehouse = new Warehouse<>();
        boxWarehouse.addItem(fish);

        Warehouse<FragileItem> fragileWarehouse = new Warehouse<>();
        fragileWarehouse.addItem(beer);

        boxWarehouse.printManifest();
        fragileWarehouse.printManifest();

        new Report<>(boxWarehouse).printReport();
        new Report<>(fragileWarehouse).printReport();
    }
}