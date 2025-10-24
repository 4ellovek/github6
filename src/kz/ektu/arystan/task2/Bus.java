package kz.ektu.arystan.task2;
public class Bus extends Vehicle implements Serviceable {
    private int seats;

    public Bus(String brand, String model, int year, int seats) {
        super(brand, model, year);
        this.seats = seats;
    }
    public void startEngine() {
        System.out.println("Автобус " + brand + " готов к маршруту. Количество мест: " + seats);
    }
    public void service() {
        System.out.println("Автобус " + brand + " прошел обслуживание.");
    }
}
