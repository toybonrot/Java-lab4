public class main {
    public static void main(String[] args) throws Exception {

        Human human = new Human(20);
        Policeman policeman = new Policeman(20, "Letinant");
        Firefighter firefighter = new Firefighter(30,"2");

        Taxi taxi1 = new Taxi("2", "1", 4);
        PoliceCar policeCar1 = new PoliceCar("4", "6", 4);
        FirefightTruck firefightTruck1 = new FirefightTruck("3", "8", 6);
        Bus bus1 = new Bus("36", "4", 20);

        taxi1.addPassenger(new Human(20));
        taxi1.addPassenger(new Human(30));
        taxi1.addPassenger(new Human(40));
        taxi1.addPassenger(new Human(50));
        taxi1.SeatsInfo();
        taxi1.removePassenger(new Human(50));
        taxi1.SeatsInfo();

        policeCar1.addPassenger(policeman);
        policeCar1.addPassenger(policeman);
        firefightTruck1.addPassenger(firefighter);
        bus1.addPassenger(policeman);
        bus1.addPassenger(firefighter);
        bus1.addPassenger(human);
        // 9 humans

        Road road1 = new Road(20);
        road1.addVehicle(taxi1);
        road1.addVehicle(policeCar1);
        road1.addVehicle(firefightTruck1);
        road1.addVehicle(bus1);
        System.out.println("Кількість людей на дорозі: " + road1.getHumanCount());
    }
}
