package kz.ektu.arystan.task2;
public class Truck extends Vehicle implements Serviceable {
    private double capacity;

    public Truck(String brand, String model, int year, double capacity) {
        super(brand, model, year);
        this.capacity = capacity;
    }

    public void startEngine() {
        System.out.println("Грузовик " + brand + " запущен. Грузоподъемность: " + capacity + " тонн.");
    }

    public void service() {
        System.out.println("Грузовик " + brand + " прошел техосмотр.");
    }
}
