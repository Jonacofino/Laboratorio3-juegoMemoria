import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Partida partidaActual;
    
    public static void main(String[] args) {
        System.out.println("¡Bienvenido al Juego de Memoria!");
        
        while (true) {
            mostrarMenu();
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea
            
            switch (opcion) {
                case 1:
                    iniciarJuego();
                    break;
                case 2:
                    if (partidaActual != null) {
                        mostrarEstadisticas();
                    } else {
                        System.out.println("No hay una partida activa.");
                    }
                    break;
                case 3:
                    System.out.println("¡Gracias por jugar!");
                    return;
                default:
                    System.out.println("Opción inválida. Intenta de nuevo.");
            }
        }
    }
    
    public static void mostrarMenu() {
        System.out.println("\n=== MENÚ PRINCIPAL ===");
        System.out.println("1. Iniciar nueva partida");
        System.out.println("2. Ver estadísticas de partida actual");
        System.out.println("3. Salir");
        System.out.print("Selecciona una opción: ");
    }
    
    public static void iniciarJuego() {
        System.out.println("\n=== NUEVA PARTIDA ===");
        
        // Pedir nombres de jugadores
        System.out.print("Nombre del Jugador 1: ");
        String nombre1 = scanner.nextLine();
        System.out.print("Nombre del Jugador 2: ");
        String nombre2 = scanner.nextLine();
        
        Jugador jugador1 = new Jugador(nombre1);
        Jugador jugador2 = new Jugador(nombre2);
        
        // Configurar tamaño del tablero
        System.out.print("Número de filas (recomendado 4): ");
        int filas = scanner.nextInt();
        System.out.print("Número de columnas (recomendado 4): ");
        int columnas = scanner.nextInt();
        
        if ((filas * columnas) % 2 != 0) {
            System.out.println("El número total de cartas debe ser par. Ajustando...");
            columnas++;
        }
        
        partidaActual = new Partida(jugador1, jugador2, filas, columnas);
        partidaActual.iniciar();
        
        System.out.println("\n¡Partida iniciada!");
        System.out.println("Jugadores: " + nombre1 + " vs " + nombre2);
        
        jugarPartida();
    }
    
    public static void jugarPartida() {
        while (!partidaActual.hayGanador()) {
            Tablero tablero = partidaActual.getTablero();
            tablero.mostrarTablero();
            
            Jugador jugadorActual = partidaActual.getJugadorActual();
            System.out.println("Turno de: " + jugadorActual.getNombre());
            System.out.println("Puntaje - " + partidaActual.getJugador1().getNombre() + ": " + 
                             partidaActual.getJugador1().getPuntaje() + " | " + 
                             partidaActual.getJugador2().getNombre() + ": " + 
                             partidaActual.getJugador2().getPuntaje());
            
            try {
                System.out.print("Primera carta - Fila (1-" + tablero.getFilas() + "): ");
                int fila1 = scanner.nextInt();
                System.out.print("Primera carta - Columna (1-" + tablero.getColumnas() + "): ");
                int col1 = scanner.nextInt();
                
                System.out.print("Segunda carta - Fila (1-" + tablero.getFilas() + "): ");
                int fila2 = scanner.nextInt();
                System.out.print("Segunda carta - Columna (1-" + tablero.getColumnas() + "): ");
                int col2 = scanner.nextInt();
                
                boolean acerto = partidaActual.jugarTurno(fila1, col1, fila2, col2);
                
                if (acerto) {
                    System.out.println(jugadorActual.getNombre() + " encontró un par y sigue jugando!");
                }
                
            } catch (Exception e) {
                System.out.println("Entrada inválida. Intenta de nuevo.");
                scanner.nextLine(); // Limpiar buffer
                continue;
            }
            
            System.out.println("\nPresiona Enter para continuar...");
            scanner.nextLine();
            scanner.nextLine();
        }
        
        // Mostrar resultados finales
        mostrarResultadosFinales();
    }
    
    public static void mostrarResultadosFinales() {
        System.out.println("\n¡PARTIDA TERMINADA!");
        partidaActual.getTablero().mostrarTablero();
        
        System.out.println("=== RESULTADOS FINALES ===");
        System.out.println(partidaActual.getJugador1().getNombre() + ": " + 
                         partidaActual.getJugador1().getPuntaje() + " puntos");
        System.out.println(partidaActual.getJugador2().getNombre() + ": " + 
                         partidaActual.getJugador2().getPuntaje() + " puntos");
        
        Jugador ganador = partidaActual.getGanador();
        if (ganador != null) {
            System.out.println("\n¡GANADOR: " + ganador.getNombre() + "!");
        } else {
            System.out.println("\n¡EMPATE!");
        }
        
        partidaActual.terminar();
    }
    
    public static void mostrarEstadisticas() {
        System.out.println("\n=== ESTADÍSTICAS DE LA PARTIDA ===");
        System.out.println(partidaActual.getJugador1().getNombre() + ": " + 
                         partidaActual.getJugador1().getPuntaje() + " puntos");
        System.out.println(partidaActual.getJugador2().getNombre() + ": " + 
                         partidaActual.getJugador2().getPuntaje() + " puntos");
        System.out.println("Turno actual: " + partidaActual.getJugadorActual().getNombre());
        System.out.println("Estado: " + (partidaActual.estaActiva() ? "Activa" : "Terminada"));
    }
}