public class Partida {
    private Jugador jugador1;
    private Jugador jugador2;
    private Tablero tablero;
    private Jugador jugadorActual;
    private boolean activa;
    
    public Partida(Jugador j1, Jugador j2, int filas, int columnas) {
        this.jugador1 = j1;
        this.jugador2 = j2;
        this.tablero = new Tablero(filas, columnas);
        this.jugadorActual = j1;
        this.activa = true;
    }
    
    public void iniciar() {
        tablero.inicializar();
        jugador1.reiniciarPuntaje();
        jugador2.reiniciarPuntaje();
        jugadorActual = jugador1;
        activa = true;
    }
    
    public boolean jugarTurno(int fila1, int col1, int fila2, int col2) {
        // Convertir a índices de array (0-based)
        fila1--; col1--; fila2--; col2--;
        
        Carta carta1 = tablero.getCarta(fila1, col1);
        Carta carta2 = tablero.getCarta(fila2, col2);
        
        if (carta1 == null || carta2 == null) {
            System.out.println("Posiciones inválidas!");
            return false;
        }
        
        if (carta1.estaDescubierta() || carta2.estaDescubierta()) {
            System.out.println("Una o ambas cartas ya están descubiertas!");
            return false;
        }
        
        if (fila1 == fila2 && col1 == col2) {
            System.out.println("No puedes seleccionar la misma carta dos veces!");
            return false;
        }
        
        // Voltear las cartas temporalmente
        carta1.voltear();
        carta2.voltear();
        
        tablero.mostrarTablero();
        System.out.println("Carta 1: " + carta1.getId());
        System.out.println("Carta 2: " + carta2.getId());
        
        try {
            Thread.sleep(2000); // Pausa para que el jugador vea las cartas
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        if (carta1.esPar(carta2)) {
            System.out.println("¡Encontraste un par!");
            jugadorActual.sumarPunto();
            return true; // El jugador sigue jugando
        } else {
            System.out.println("No es un par. Las cartas se voltean.");
            carta1.voltear(); // Volver a ocultar
            carta2.voltear(); // Volver a ocultar
            cambiarTurno();
            return false;
        }
    }
    
    public void cambiarTurno() {
        jugadorActual = (jugadorActual == jugador1) ? jugador2 : jugador1;
    }
    
    public boolean hayGanador() {
        return tablero.todasDescubiertas();
    }
    
    public Jugador getGanador() {
        if (!hayGanador()) {
            return null;
        }
        
        if (jugador1.getPuntaje() > jugador2.getPuntaje()) {
            return jugador1;
        } else if (jugador2.getPuntaje() > jugador1.getPuntaje()) {
            return jugador2;
        } else {
            return null; // Empate
        }
    }
    
    public Jugador getJugadorActual() {
        return jugadorActual;
    }
    
    public Tablero getTablero() {
        return tablero;
    }
    
    public Jugador getJugador1() {
        return jugador1;
    }
    
    public Jugador getJugador2() {
        return jugador2;
    }
    
    public boolean estaActiva() {
        return activa;
    }
    
    public void terminar() {
        activa = false;
    }
}