public abstract class Jugador extends Combatiente {
    protected Item[] items;

    public Jugador(String nombre, int vida, int ataque, boolean esJefe, Item[] items) {
        super(nombre, vida, ataque, esJefe);
        this.items = items;
    }

    public void usarItem(int index) {
        if (index >= 0 && index < items.length) {
            items[index].usar(this);
        }
    }

    public abstract void habilidadEspecial();
}
