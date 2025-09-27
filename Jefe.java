public class Jefe extends Enemigo {
    public Jefe(boolean esJefe) {
        super("Jefe Final", esJefe ? 200 : 100, esJefe ? 40 : 20, esJefe, "Jefe");
    }

    @Override
    public void habilidadEspecial() {
        System.out.println(nombre + " lanza un rugido devastador.");
    }

    public void regenerar() {
        vida += 20;
        System.out.println(nombre + " se regenera y ahora tiene " + vida + " puntos de vida.");
    }
}
