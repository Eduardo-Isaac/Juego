public class Principal {
    public static void main(String[] args) {
        Item[] items = { new Item("Poción", 2), new Bomba("Bomba", 1) };
        Jugador jugador = new Guerrero("Eduardo", items);

        Enemigo[] enemigos = {
            new Esqueleto(false),
            new Jefe(true)
        };

        Batalla batalla = new Batalla(jugador, enemigos);
        batalla.iniciarBatalla();
    }

    public static void mostrarMenu() {
        System.out.println("1. Atacar\n2. Usar item\n3. Habilidad especial\n4. Salir");
    }

    public static void pedirDatos() {
        System.out.println("Aquí se pedirían datos al usuario...");
    }
}
