public class Car extends Vehicle {
    
    public Car(int id, int locatie) {
        super(id, locatie);
    }
    
    @Override
    public String getTip() {
        return "Masina";
    }
    
    @Override
    public String toString() {
        return "Masina #" + id + " la km " + locatie;
    }
}
