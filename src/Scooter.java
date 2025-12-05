public class Scooter extends Vehicle {
    private int autonomie;  
    
    public Scooter(int id, int locatie, int autonomie) {
        super(id, locatie);
        this.autonomie = autonomie;
    }
    
    public int getAutonomie() {
        return autonomie;
    }
    
    public boolean poateFaceCursa(int distantaCursa) {
        return autonomie >= (distantaCursa * 0.5);
    }
    
    @Override
    public String getTip() {
        return "Scooter";
    }
    
    @Override
    public String toString() {
        return "Scooter #" + id + " la km " + locatie + " (autonomie: " + autonomie + " km)";
    }
}
