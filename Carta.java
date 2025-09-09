public class Carta {
    private int id;
    private boolean descubierta;
    
    public Carta(int id) {
        this.id = id;
        this.descubierta = false;
    }
    
    public void voltear() {
        descubierta = !descubierta;
    }
    
    public boolean estaDescubierta() {
        return descubierta;
    }
    
    public boolean esPar(Carta otra) {
        return this.id == otra.id;
    }
    
    public int getId() {
        return id;
    }
}