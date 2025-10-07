package juego;

public class ItemCurar extends Item {
    public ItemCurar() {
        super("Poción de curación", 2);
    }

    @Override
    public void usar(Jugador jugador) {
        jugador.setVida(jugador.getVida() + 30);
        System.out.println(jugador.getNombre() + " se cura 30 puntos de vida.");
    }
}

