package juego;

public class Enemigo {
    private String tipo;
    private int vida;
    private int ataque;

    public Enemigo(String tipo, int vida, int ataque) {
        this.tipo = tipo;
        this.vida = vida;
        this.ataque = ataque;
    }

    public String getTipo() {
        return tipo;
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

    public void atacar(Jugador jugador) {
        System.out.println(tipo + " ataca a " + jugador.getNombre() + " causando " + ataque + " de daño.");
        jugador.setVida(jugador.getVida() - ataque);
    }

    public void habilidad() {
        System.out.println(tipo + " usa una habilidad especial.");
    }

    public void pasarTurno() {
        System.out.println(tipo + " pasa su turno.");
    }
}

