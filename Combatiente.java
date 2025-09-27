public abstract class Combatiente {
    protected String nombre;
    protected int vida;
    protected int ataque;
    protected boolean esJefe;

    public Combatiente(String nombre, int vida, int ataque, boolean esJefe) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.esJefe = esJefe;
    }

    public void atacar(Combatiente objetivo) {
        System.out.println(nombre + " ataca a " + objetivo.nombre + " con " + ataque + " puntos de daño.");
        objetivo.vida -= ataque;
        if (objetivo.vida <= 0) {
            System.out.println(objetivo.nombre + " ha sido derrotado.");
        }
    }

    public String getNombre() { return nombre; }
    public int getVida() { return vida; }
    public boolean estaVivo() { return vida > 0; }
}
