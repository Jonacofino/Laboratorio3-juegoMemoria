import java.util.*;

public class Tablero {
    private int filas;
    private int columnas;
    private Carta[][] cartas;
    
    public Tablero(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.cartas = new Carta[filas][columnas];
        inicializar();
    }
    
    public void inicializar() {
        List<Integer> ids = new ArrayList<>();
        int totalCartas = filas * columnas;
        
        // Crear pares de cartas
        for (int i = 1; i <= totalCartas / 2; i++) {
            ids.add(i);
            ids.add(i);
        }
        
        // Mezclar aleatoriamente
        Collections.shuffle(ids);
        
        // Colocar cartas en el tablero
        int index = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                cartas[i][j] = new Carta(ids.get(index));
                index++;
            }
        }
    }
    
    public Carta getCarta(int fila, int columna) {
        if (fila >= 0 && fila < filas && columna >= 0 && columna < columnas) {
            return cartas[fila][columna];
        }
        return null;
    }
    
    public void mostrarTablero() {
        System.out.println("\n=== TABLERO ===");
        System.out.print("   ");
        for (int j = 0; j < columnas; j++) {
            System.out.printf("%3d", j + 1);
        }
        System.out.println();
        
        for (int i = 0; i < filas; i++) {
            System.out.printf("%2d ", i + 1);
            for (int j = 0; j < columnas; j++) {
                if (cartas[i][j].estaDescubierta()) {
                    System.out.printf("%3d", cartas[i][j].getId());
                } else {
                    System.out.print("  *");
                }
            }
            System.out.println();
        }
        System.out.println();
    }
    
    public boolean todasDescubiertas() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (!cartas[i][j].estaDescubierta()) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public int getFilas() {
        return filas;
    }
    
    public int getColumnas() {
        return columnas;
    }
}