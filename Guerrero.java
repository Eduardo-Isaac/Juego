public class Guerrero extends Jugador {
    public Guerrero(String nombre, Item[] items) {
        super(nombre, 120, 25, false, items);
    }

    @Override
    public void habilidadEspecial() {
        System.out.println(nombre + " usa su golpe poderoso");
    }
}
