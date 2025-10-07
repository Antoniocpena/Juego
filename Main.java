package juego;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ControladorJuego juego = new ControladorJuego(sc);
        juego.iniciarJuego();
        sc.close();
    }
}

