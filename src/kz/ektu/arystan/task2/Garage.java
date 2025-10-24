package kz.ektu.arystan.task2;
import java.util.ArrayList;
import java.util.List;
public class Garage<T extends Vehicle> {
    private List<T> vehicles = new ArrayList<>();
    public void addVehicle(T vehicle) throws GarageFullException {
        if (vehicles.size() >= 10) {
            throw new GarageFullException("Гараж переполнен! Нельзя добавить больше 10 машин.");
        }
        vehicles.add(vehicle);
    }
    public void removeVehicle(T vehicle) {
        vehicles.remove(vehicle);
    }
    public void printAll() {
        System.out.println("Список транспорта:");
        for (T v : vehicles) {
            System.out.println(v);
        }
    }
    public List<T> getVehicles() {
        return vehicles;
    }
}
