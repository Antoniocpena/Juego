package juego;

public class ItemPotenciar extends Item {
    public ItemPotenciar() {
        super("Poción de ataque", 3);
    }

    @Override
    public void usar(Jugador jugador) {
        System.out.println(jugador.getNombre() + " aumenta su poder de ataque temporalmente.");
    }
}

