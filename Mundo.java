public class Mundo {
    protected String nombre;
    private int vida;
    private String especie;
    private String poder;
    private int ataque;

    public Mundo(String nombre,int vida, String especie, String poder, int ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.especie = especie;
        this.poder = poder;
        this.ataque = ataque;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        if (vida > 0) {
            this.vida = vida;
        } else {
            this.vida = 0;
            System.out.println(this.nombre + " está muerto.");
        }
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }


    public String getPoder() {
        return poder;
    }

    public void setPoder(String poder) {
        this.poder = poder;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        if (ataque > 0) {
            this.ataque = ataque;
        } else {
            System.out.println("En la batalla no puede quedarse nadie sin atacar");
        }
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Vida: " + this.vida);
        System.out.println("Especie: " + this.especie);
        System.out.println("Poder: " + this.poder);
        System.out.println("Ataque: " + this.ataque);
    }

    public void atacar(Mundo atacado) {
        System.out.println(this.nombre + " ataca a " + atacado);
    }
}
