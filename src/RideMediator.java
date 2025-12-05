import java.util.ArrayList;
import java.util.List;

public class RideMediator {
    private List<Vehicle> vehicule;
    
    public RideMediator() {
        this.vehicule = new ArrayList<>();
    }
        public void adaugaVehicul(Vehicle vehicul) {
        vehicule.add(vehicul);
    }
    
    // Gaseste cele mai apropiate 3 vehicule pentru client
    public List<Vehicle> gasesteVehicule(Client client, int distantaCursa) {
        List<Vehicle> disponibile = new ArrayList<>();
        
        for (Vehicle vehicul : vehicule) {
            if (vehicul.esteInCursa()) {
                continue;
            }
            
            if (vehicul instanceof Scooter) {
                Scooter scooter = (Scooter) vehicul;
                if (!scooter.poateFaceCursa(distantaCursa)) {
                    continue; // Skip daca nu poate face macar 50% din cursa
                }
            }
            
            disponibile.add(vehicul);
        }
        
        disponibile.sort((v1, v2) -> {
            int dist1 = v1.calculeazaDistanta(client.getLocatie());
            int dist2 = v2.calculeazaDistanta(client.getLocatie());
            return Integer.compare(dist1, dist2);
        });
        
        List<Vehicle> rezultat = new ArrayList<>();
        for (int i = 0; i < Math.min(3, disponibile.size()); i++) {
            rezultat.add(disponibile.get(i));
        }
        
        return rezultat;
    }
    
    public void alocaVehicul(Vehicle vehicul) {
        vehicul.setInCursa(true);
        System.out.println("Vehicul alocat: " + vehicul);
    }
    
    public void elibereazaVehicul(Vehicle vehicul) {
        vehicul.setInCursa(false);
        System.out.println("Vehicul eliberat: " + vehicul);
    }
}
