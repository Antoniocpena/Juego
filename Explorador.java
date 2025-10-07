package juego;

public class Explorador extends Jugador {
    public Explorador(String nombre) {
        super(nombre, 100, 25, 5);
    }

    @Override
    public void usarItem(Item item) {
        System.out.println(getNombre() + " usa el item: " + item.getNombre());
        item.usar(this);
    }
}

