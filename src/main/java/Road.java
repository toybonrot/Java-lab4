import java.util.ArrayList;
import java.util.List;

public class Road {
    public int maxCapacity;
    public List<Vehicle<? extends Human>> vehicles;

    public Road(int maxCapacity) {
        vehicles = new ArrayList<>();
        this.maxCapacity = maxCapacity;
    }

    public void addVehicle(Vehicle<? extends Human> vehicle) {
        if (vehicles.size() >= maxCapacity) {
            throw new IllegalStateException("Немає місць на дорозі!");
        }
        vehicles.add(vehicle);
    }

    public void removeVehicle(Vehicle<? extends Human> vehicle) {
        if (!vehicles.remove(vehicle)) {
            throw new IllegalStateException("Транспорт не найдено!");
        }
    }

    public int getHumanCount() {
        int count = 0;
        for(Vehicle<? extends Human> vehicle : vehicles) {
            count += vehicle.seats.size();
        }
        return count;
    }
}
