import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    @Test
    public void testAddRemovePassenger() {
        Human human = new Human(20);
        Policeman policeman = new Policeman(20, "1");
        Firefighter firefighter = new Firefighter(23, "4");
        Taxi taxi = new Taxi("2", "1", 4);

        taxi.addPassenger(human);
        assertEquals(1, taxi.seats.size());
        taxi.removePassenger(human);
        assertEquals(0, taxi.seats.size());
        taxi.addPassenger(human);
        taxi.addPassenger(policeman);
        taxi.addPassenger(firefighter);
        assertEquals(3, taxi.seats.size());
    }

    @Test
    public void testMaxCapacity() {
        Policeman human = new Policeman(20, "2");
        Taxi taxi = new Taxi("2", "1", 1);
        taxi.addPassenger(human);
        assertThrows(IllegalStateException.class, () -> taxi.addPassenger(human));
    }

}
