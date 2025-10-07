package juego;

public abstract class Item {
    private String nombre;
    private int tiempoCarga;

    public Item(String nombre, int tiempoCarga) {
        this.nombre = nombre;
        this.tiempoCarga = tiempoCarga;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTiempoCarga() {
        return tiempoCarga;
    }

    public abstract void usar(Jugador jugador);
}

