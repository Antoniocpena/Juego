package juego;

public abstract class Jugador {
    private String nombre;
    private int vida;
    private int ataque;
    private int capacidadCarga;

    public Jugador(String nombre, int vida, int ataque, int capacidadCarga) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.capacidadCarga = capacidadCarga;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    public void atacar(Enemigo enemigo) {
        System.out.println(nombre + " ataca a " + enemigo.getTipo() + " causando " + ataque + " de daño.");
        enemigo.setVida(enemigo.getVida() - ataque);
    }

    public abstract void usarItem(Item item);

    public void pasarTurno() {
        System.out.println(nombre + " pasa su turno.");
    }
}

