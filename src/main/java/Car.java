public abstract class Car<T extends Human> extends Vehicle<T>{

    public Car(String brand, String model, int maxSeats) {
        super(brand, model, maxSeats);
    }
}
