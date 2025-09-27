public class Item {
    private String nombre;
    private int cantidad;

    public Item(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public void usar(Jugador jugador) {
        if (cantidad > 0) {
            System.out.println(jugador.getNombre() + " usa " + nombre);
            cantidad--;
        } else {
            System.out.println("No quedan " + nombre);
        }
    }

    public boolean tiene() {
        return cantidad > 0;
    }

    @Override
    public String toString() {
        return nombre + " (x" + cantidad + ")";
    }
}
