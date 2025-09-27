public class Bomba extends Item {

    public Bomba(String nombre, int cantidad) {
        super(nombre, cantidad);
    }

    public void usar(Combatiente enemigo) {
        System.out.println("Explota la bomba en: " + enemigo.getNombre() + "!");
        enemigo.atacar(new Combatiente("Bomba", 0, 20, false) {
            @Override
            public void atacar(Combatiente c) { }
        });
    }
}
