import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {
    public String brand;
    public String model;
    public int maxSeats;
    public List<T> seats;

    public Vehicle(String brand, String model, int maxSeats) {
        this.brand = brand;
        this.model = model;
        this.maxSeats = maxSeats;
        this.seats = new ArrayList<>();
    }

    public void SeatsInfo() {
        System.out.println("Максимальна кількість місць: " + this.maxSeats);
        System.out.println("Зайнята кількість місць: " + this.seats.size());
    }

    public void addPassenger(T passenger) {
        if (this.seats.size() >= this.maxSeats) {
            throw new IllegalStateException("Немає вільних місць!");
        }
        this.seats.add(passenger);
    }

    public void removePassenger(T passenger) {
        if (!this.seats.remove(passenger)) {
            throw new IllegalStateException("Пасажир не знайден!");
        }
    }

};

