public class Esqueleto extends Enemigo {
    public Esqueleto(boolean esJefe) {
        super(esJefe ? "Esqueleto Jefe" : "Esqueleto", esJefe ? 80 : 50, esJefe ? 20 : 10, esJefe, "Esqueleto");
    }

    @Override
    public void habilidadEspecial() {
        System.out.println(nombre + " invoca huesos mágicos.");
    }

    public void esquivar() {
        System.out.println(nombre + " esquiva el ataque.");
    }
}