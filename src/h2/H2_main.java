package h2;

public class H2_main {
    public static void main(String[] args) {
        // Testen der Klassen
        Bus busA = new Bus();
        Bus busB = new Bus();

        // Passagiere erstellen
        Passenger anna = new Passenger("Anna", 5, true);
        Passenger ben = new Passenger("Ben", 3, true); // Hat weniger Stationen geplant
        Passenger clara = new Passenger("Clara", 5, false); // Kein Ticket

        // Einsteigen in Bus A
        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        System.out.println("Bus A Passagiere vor Transfer: " + busA.passengers.size()); // Sollte 3 sein

        // Transfer Test (Anna und Clara sollen in Bus B)
        String[] transferList = {"Anna", "Clara"};
        busA.transferPassengers(busB, transferList);

        System.out.println("Bus A Passagiere nach Transfer: " + busA.passengers.size()); // Sollte 1 sein (Ben)
        System.out.println("Bus B Passagiere nach Transfer: " + busB.passengers.size()); // Sollte 2 sein (Anna, Clara)
        
        // Test nextStop
        busA.nextStop(); // Ben fährt eine Station (visited wird 1)
        System.out.println("Ben visited: " + ben.visited);
    }
}