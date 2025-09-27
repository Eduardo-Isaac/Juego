public class Explorador extends Jugador {
    public Explorador(String nombre, Item[] items) {
        super(nombre, 100, 20, false, items);
    }

    @Override
    public void habilidadEspecial() {
        System.out.println(nombre + " usa su agilidad para esquivar");
    }
}
