public abstract class Enemigo extends Combatiente {
    protected String tipoEnemigo;

    public Enemigo(String nombre, int vida, int ataque, boolean esJefe, String tipoEnemigo) {
        super(nombre, vida, ataque, esJefe);
        this.tipoEnemigo = tipoEnemigo;
    }

    public abstract void habilidadEspecial();
    public void mostrarMensaje() {
        System.out.println("Soy un " + tipoEnemigo + " listo para la batalla.");
    }
}
