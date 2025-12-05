import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("=== BOLT APP - SIMULARE SIMPLA ===\n");
        
        RideMediator mediator = new RideMediator();
        
        mediator.adaugaVehicul(new Car(1, 10));      
        mediator.adaugaVehicul(new Scooter(101, 25, 3)); 
        mediator.adaugaVehicul(new Car(2, 50));      
        mediator.adaugaVehicul(new Scooter(102, 65, 8)); 
        mediator.adaugaVehicul(new Car(3, 95));      
        
        System.out.println("Sistem initializat: 3 masini (km 10, 50, 95) si 2 scootere (km 25, 65)\n");
        System.out.println("==========================================\n");
        
        // SCENARIUL 1: Client la km 40, vrea sa mearga 3 km
        System.out.println("SCENARIUL 1:");
        Client client1 = new Client(1, 40);
        System.out.println(client1 + " doreste o cursa de 3 km");
        
        List<Vehicle> optiuni1 = mediator.gasesteVehicule(client1, 3);
        System.out.println("\nCele mai apropiate 3 optiuni:");
        for (int i = 0; i < optiuni1.size(); i++) {
            Vehicle v = optiuni1.get(i);
            int distanta = v.calculeazaDistanta(client1.getLocatie());
            System.out.println((i + 1) + ". " + v + " (distanta: " + distanta + " km)");
            
            if (v instanceof Scooter) {
                Scooter s = (Scooter) v;
                System.out.println("   -> Poate face " + s.getAutonomie() + " km, cursa e 3 km");
            }
        }
        
        // Aloca primul vehicul
        if (!optiuni1.isEmpty()) {
            System.out.println("\nClientul alege prima optiune:");
            mediator.alocaVehicul(optiuni1.get(0));
        }
        
        System.out.println("\n==========================================\n");
        
        // SCENARIUL 2: Alt client, scooter-ul cu 2km autonomie e prea slab
        System.out.println("SCENARIUL 2:");
        Client client2 = new Client(2, 25);
        System.out.println(client2 + " doreste o cursa de 6 km");
        
        List<Vehicle> optiuni2 = mediator.gasesteVehicule(client2, 6);
        System.out.println("\nCele mai apropiate 3 optiuni:");
        System.out.println("(Scooter #101 cu 2 km autonomie NU apare, nu poate face 50% din 6 km)");
        for (int i = 0; i < optiuni2.size(); i++) {
            Vehicle v = optiuni2.get(i);
            int distanta = v.calculeazaDistanta(client2.getLocatie());
            System.out.println((i + 1) + ". " + v + " (distanta: " + distanta + " km)");
            
            if (v instanceof Scooter) {
                Scooter s = (Scooter) v;
                if (s.getAutonomie() < 6) {
                    System.out.println("   -> Poate face doar " + s.getAutonomie() + " km din 6 km necesari");
                } else {
                    System.out.println("   -> Poate face " + s.getAutonomie() + " km, suficient pentru 6 km");
                }
            }
        }
        
        System.out.println("\n==========================================\n");
        
        // SCENARIUL 3: Client la capat de scala
        System.out.println("SCENARIUL 3:");
        Client client3 = new Client(3, 95);
        System.out.println(client3 + " doreste o cursa de 2 km");
        
        List<Vehicle> optiuni3 = mediator.gasesteVehicule(client3, 2);
        System.out.println("\nCele mai apropiate 3 optiuni:");
        for (int i = 0; i < optiuni3.size(); i++) {
            Vehicle v = optiuni3.get(i);
            int distanta = v.calculeazaDistanta(client3.getLocatie());
            System.out.println((i + 1) + ". " + v + " (distanta: " + distanta + " km)");
        }
        
        System.out.println("\n==========================================");
        System.out.println("\n*** DESIGN PATTERNS FOLOSITE ***\n");
        System.out.println("1. MEDIATOR PATTERN (RideMediator):");
        System.out.println("   - Coordoneaza interactiunile dintre clienti si vehicule");
        System.out.println("   - Gaseste vehiculele disponibile");
        System.out.println("   - Valideaza autonomia pentru scootere");
        System.out.println("   - Sorteaza dupa distanta");
        System.out.println("   - Aloca si elibereaza vehicule\n");
        
        System.out.println("2. STRATEGY PATTERN (in Vehicle si subclase):");
        System.out.println("   - Fiecare tip de vehicul (Car, Scooter) are propria strategie");
        System.out.println("   - Car: nu are restrictii de autonomie");
        System.out.println("   - Scooter: valideaza daca poate face min 50% din cursa");
        System.out.println("   - Metoda abstracta getTip() implementata diferit");
    }
}
