public class Troll extends Mundo {
    private int fuerza;

    public Troll(String nombre, int vida, String especie, String poder, int ataque, int fuerza) {
        super(nombre, vida, especie, poder, ataque);
        this.fuerza = fuerza;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Fuerza: " + this.fuerza);
        System.out.println();
    }

    @Override
    public void atacar(Mundo atacado) {
        System.out.println(this.nombre + " ataca a " + atacado.getNombre());
        int daño = this.fuerza + this.getAtaque();
        atacado.setVida(atacado.getVida() - daño);
        System.out.println("Causa " + daño + " de daño a " + atacado.getNombre() + ". Vida restante: " + atacado.getVida() + "\n");
    }
}
