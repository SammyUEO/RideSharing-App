public class Client {
    private int id;
    private int locatie; // 1-100 km pe axa
    
    public Client(int id, int locatie) {
        this.id = id;
        this.locatie = locatie;
    }
    
    public int getId() {
        return id;
    }
    
    public int getLocatie() {
        return locatie;
    }
    
    @Override
    public String toString() {
        return "Client #" + id + " la km " + locatie;
    }
}
