package h1;

public class H1_main {
    public static void main(String[] args) {
        // Erstellen der Liste
        PrioListe wartezimmer = new PrioListe();

        // Patienten nach dem Beispiel erstellen
        Patient a = new Patient("carl", 1);
        Patient b = new Patient("tom", 10);
        Patient c = new Patient("jerry", 5);

        // Hinzufügen (die PrioListe sortiert diese intern)
        wartezimmer.addPatient(a);
        wartezimmer.addPatient(b);
        wartezimmer.addPatient(c);

        // Den neuen Patienten D mit Prio 7 hinzufügen
        Patient d = new Patient("peter", 7);
        wartezimmer.addPatient(d);

        // Test: Wer ist an welcher Stelle?
        // Nach Prio (1, 5, 7, 10) müsste die Reihenfolge A, C, D, B sein.
        System.out.println("Position von carl : " + wartezimmer.getPosition(a));
        System.out.println("Position von jerry : " + wartezimmer.getPosition(c));
        System.out.println("Position von peter : " + wartezimmer.getPosition(d));
        System.out.println("Position von tom : " + wartezimmer.getPosition(b));

        // Test: Nächsten Patienten aufrufen
        Patient aufruf = wartezimmer.getNextPatient();
        System.out.println("Patient " + aufruf.getName() + " bitte in Behandlungszimmer 1.");
        
        // Nach dem Aufruf von A rutschen alle nach
        System.out.println("Neue Position von peter : " + wartezimmer.getPosition(d));
    }
}

