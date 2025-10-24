package kz.ektu.arystan.task2;
public class Main {
    public static void main(String[] args) {
        try {
            Garage<Car> carGarage = new Garage<>();
            Garage<Truck> truckGarage = new Garage<>();

            carGarage.addVehicle(new Car("Toyota", "Camry", 2021, "бензин"));
            carGarage.addVehicle(new Car("Tesla", "Model 3", 2022, "электричество"));

            truckGarage.addVehicle(new Truck("Volvo", "FH16", 2020, 25));

            carGarage.printAll();
            truckGarage.printAll();

            for (Car c : carGarage.getVehicles()) {
                c.startEngine();
                c.service();
            }

            for (Truck t : truckGarage.getVehicles()) {
                t.startEngine();
                t.service();
            }

        } catch (GarageFullException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
