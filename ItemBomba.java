package juego;

public class ItemBomba extends Item {
    public ItemBomba() {
        super("Bomba", 1);
    }

    @Override
    public void usar(Jugador jugador) {
        System.out.println(jugador.getNombre() + " lanza una bomba al enemigo.");
    }
}

