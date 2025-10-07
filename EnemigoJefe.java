package juego;

public class EnemigoJefe extends Enemigo {
    private String habilidadEspecial;

    public EnemigoJefe(String tipo, int vida, int ataque, String habilidadEspecial) {
        super(tipo, vida, ataque);
        this.habilidadEspecial = habilidadEspecial;
    }

    public void habilidadJefe() {
        System.out.println("El jefe usa su habilidad especial: " + habilidadEspecial);
    }
}

