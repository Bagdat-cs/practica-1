import java.util.ArrayList;
import java.util.List;

abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void startEngine() {
        System.out.println(brand + " " + model + ": двигатель запущен.");
    }

    public void stopEngine() {
        System.out.println(brand + " " + model + ": двигатель остановлен.");
    }

    public abstract void displayInfo();
}

class Car extends Vehicle {
    private int doors;
    private String transmission;

    public Car(String brand, String model, int year, int doors, String transmission) {
        super(brand, model, year);
        this.doors = doors;
        this.transmission = transmission;
    }

    @Override
    public void displayInfo() {
        System.out.println("Автомобиль: " + brand + " " + model + " (" + year + "), " +
                doors + " дверей, трансмиссия: " + transmission);
    }
}

class Motorcycle extends Vehicle {
    private String bodyType;
    private boolean hasBox;

    public Motorcycle(String brand, String model, int year, String bodyType, boolean hasBox) {
        super(brand, model, year);
        this.bodyType = bodyType;
        this.hasBox = hasBox;
    }

    @Override
    public void displayInfo() {
        System.out.println("Мотоцикл: " + brand + " " + model + " (" + year + "), " +
                "Тип кузова: " + bodyType + ", Бокс: " + (hasBox ? "Есть" : "Нет"));
    }
}

class Garage {
    private List<Vehicle> vehicles = new ArrayList<>();

    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
        System.out.println("Транспортное средство добавлено в гараж.");
    }

    public void removeVehicle(Vehicle vehicle) {
        vehicles.remove(vehicle);
        System.out.println("Транспортное средство удалено из гаража.");
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }
}

class Fleet {
    private List<Garage> garages = new ArrayList<>();

    public void addGarage(Garage garage) {
        garages.add(garage);
        System.out.println("Гараж добавлен в автопарк.");
    }

    public void removeGarage(Garage garage) {
        garages.remove(garage);
        System.out.println("Гараж удалён из автопарка.");
    }

    public Vehicle findVehicle(String model) {
        for (Garage garage : garages) {
            for (Vehicle vehicle : garage.getVehicles()) {
                if (vehicle.model.equalsIgnoreCase(model)) {
                    return vehicle;
                }
            }
        }
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("Toyota", "Camry", 2020, 4, "Автомат");
        Motorcycle moto1 = new Motorcycle("Yamaha", "MT-07", 2021, "Спорт", true);

        Garage garage1 = new Garage();
        garage1.addVehicle(car1);
        garage1.addVehicle(moto1);

        Fleet fleet = new Fleet();
        fleet.addGarage(garage1);

        car1.startEngine();
        moto1.displayInfo();

        Vehicle found = fleet.findVehicle("Camry");
        if (found != null) {
            System.out.println("Найдено транспортное средство:");
            found.displayInfo();
        } else {
            System.out.println("Транспортное средство не найдено.");
        }
    }
}
