package juego;

public class Guerrero extends Jugador {
    public Guerrero(String nombre) {
        super(nombre, 150, 40, 2);
    }

    @Override
    public void usarItem(Item item) {
        System.out.println(getNombre() + " usa el item: " + item.getNombre());
        item.usar(this);
    }
}

