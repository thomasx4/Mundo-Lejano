public class Elfo extends Mundo {
    private int Intelecto;

    public Elfo(String nombre, int vida, String raza, String poder, int ataque, int Intelecto) {
        super(nombre, vida, raza, poder, ataque);
        this.Intelecto = Intelecto;
    }

    public int getIntelecto() {
        return Intelecto;
    }

    public void setIntelecto(int Intelecto) {
        if (Intelecto > 0) {
            this.Intelecto = Intelecto;
        } else {
            System.out.println("No podés ser tan estúpido");
        }
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("IQ: " + this.Intelecto);
        System.out.println();
    }

    @Override
    public void atacar(Mundo atacado) {
        int daño;
        if (this.getAtaque() > (this.getIntelecto() * 0.5)) {
            daño = this.getIntelecto() + this.getAtaque();
            System.out.println(this.nombre + " usa su intelecto y ataca a " + atacado.getNombre());
        } else {
            daño = this.getIntelecto();
            System.out.println(this.nombre + " realiza un ataque básico a " + atacado.getNombre());
        }
        atacado.setVida(atacado.getVida() - daño);
        System.out.println("Causa " + daño + " de daño. Vida restante de " + atacado.getNombre() + ": " + atacado.getVida() + "\n");
    }
}
