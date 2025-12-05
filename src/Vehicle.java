// Clasa de baza pentru toate vehiculele
public abstract class Vehicle {
    protected int id;
    protected int locatie; // 1-100 km pe axa
    protected boolean inCursa;
    
    public Vehicle(int id, int locatie) {
        this.id = id;
        this.locatie = locatie;
        this.inCursa = false;
    }
    
    public int getId() {
        return id;
    }
    
    public int getLocatie() {
        return locatie;
    }
    
    public boolean esteInCursa() {
        return inCursa;
    }
    
    public void setInCursa(boolean inCursa) {
        this.inCursa = inCursa;
    }
    
    // Calculeaza distanta fata de o locatie data
    public int calculeazaDistanta(int locatieClient) {
        return Math.abs(this.locatie - locatieClient);
    }
    
    public abstract String getTip();
}
