package juego;

import java.util.*;

public class ControladorJuego {
    private Jugador jugador;
    private List<Enemigo> enemigos;
    private EnemigoJefe jefe;
    private Scanner sc;

    public ControladorJuego(Scanner sc) {
        this.sc = sc;
    }

    public void iniciarJuego() {
        System.out.print("Ingrese el nombre de su jugador: ");
        String nombre = sc.nextLine();

        System.out.print("Elija tipo de jugador (1. Guerrero / 2. Explorador): ");
        int tipo = sc.nextInt();
        sc.nextLine(); // limpiar el salto de línea

        if (tipo == 1)
            jugador = new Guerrero(nombre);
        else
            jugador = new Explorador(nombre);

        crearEnemigos();
        crearJefe();

        System.out.println("\n--- ¡Comienza la batalla! ---");
        for (Enemigo enemigo : enemigos) {
            jugador.atacar(enemigo);
            if (enemigo.getVida() > 0) enemigo.atacar(jugador);
        }

        jefe.atacar(jugador);
        jefe.habilidadJefe();

        System.out.println("\nFin del combate.");
    }

    private void crearEnemigos() {
        enemigos = new ArrayList<>();
        Random r = new Random();
        int cantidad = 1 + r.nextInt(3);
        String[] tipos = {"Esqueleto", "Zombie", "Caballero Negro"};

        for (int i = 0; i < cantidad; i++) {
            String tipo = tipos[r.nextInt(tipos.length)];
            enemigos.add(new Enemigo(tipo, 50 + r.nextInt(50), 15 + r.nextInt(10)));
        }

        System.out.println("Aparecen " + cantidad + " enemigos.");
    }

    private void crearJefe() {
        jefe = new EnemigoJefe("Jefe Final", 300, 50, "Curarse");
        System.out.println("¡Ha aparecido el " + jefe.getTipo() + "!");
    }
}
