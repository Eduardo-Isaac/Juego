import java.util.Random;
import java.util.Scanner;

public class Batalla {
    private Jugador jugador;
    private Enemigo[] enemigos;
    private int turnoActual;
    private Scanner teclado = new Scanner(System.in);

    public Batalla(Jugador jugador, Enemigo[] enemigos) {
        this.jugador = jugador;
        this.enemigos = enemigos;
        this.turnoActual = 0;
    }

    public void iniciarBatalla() {
        System.out.println("comienza la batalla entre " + jugador.getNombre() + " y los enemigos");
        for (Enemigo e : enemigos) {
            e.mostrarMensaje();
        }

        while (jugador.estaVivo() && quedaEnemigoVivo()) {
            turno();
            turnoActual++;
        }

        // Resultado final
        if (jugador.estaVivo()) {
            System.out.println(jugador.getNombre() + " ha ganado la batalla.");
        } else {
            System.out.println("El jugador ha sido derrotado...");
        }
    }

    private void turno() {
        System.out.println("\n--- Turno " + (turnoActual + 1) + " ---");

        // Turno del jugador
        if (jugador.estaVivo()) {
            mostrarMenu();
            int opcion = teclado.nextInt();

            switch (opcion) {
                case 1: // atacar
                    atacarEnemigo();
                    break;
                case 2: // habilidad especial
                    jugador.habilidadEspecial();
                    break;
                case 3: // pasar turno
                    System.out.println(jugador.getNombre() + " decide esperar.");
                    break;
                default:
                    System.out.println("Opción no válida, pierdes el turno.");
            }
        }

        // Turno de los enemigos
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) {
                e.atacar(jugador);
            }
        }
    }

    private void atacarEnemigo() {
        System.out.println("Elige un enemigo para atacar:");
        for (int i = 0; i < enemigos.length; i++) {
            if (enemigos[i].estaVivo()) {
                System.out.println((i + 1) + ". " + enemigos[i].getNombre() + " (vida: " + enemigos[i].getVida() + ")");
            }
        }
        int eleccion = teclado.nextInt() - 1;
        if (eleccion >= 0 && eleccion < enemigos.length && enemigos[eleccion].estaVivo()) {
            jugador.atacar(enemigos[eleccion]);
        } else {
            System.out.println("Elección inválida.");
        }
    }

    private void mostrarMenu() {
        System.out.println("\nAcciones disponibles:");
        System.out.println("1. Atacar");
        System.out.println("2. Habilidad especial");
        System.out.println("3. Pasar turno");
        System.out.print("Elige una opcion: ");
    }

    private boolean quedaEnemigoVivo() {
        for (Enemigo e : enemigos) {
            if (e.estaVivo()) return true;
        }
        return false;
    }
}
