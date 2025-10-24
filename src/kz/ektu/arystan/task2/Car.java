package kz.ektu.arystan.task2;
public class Car extends Vehicle implements Serviceable {
    private String fuelType;

    public Car(String brand, String model, int year, String fuelType) {
        super(brand, model, year);
        this.fuelType = fuelType;
    }
    public void startEngine() {
        System.out.println("Машина " + brand + " заводится на " + fuelType + ".");
    }
    public void service() {
        System.out.println("ТО автомобиля " + brand + " выполнено.");
    }
}
