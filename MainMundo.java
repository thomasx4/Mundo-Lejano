import java.util.Scanner;

public class MainMundo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" PERSONAJES ");

        //  Troll
        System.out.println("\nPersonaje troll:");
        System.out.print("Nombre: ");
        String nombreTroll = sc.nextLine();
        System.out.print("Vida inicial: ");
        int vidaTroll = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Especie: ");
        String razaTroll = sc.nextLine();
        System.out.print("Poder: ");
        String poderTroll = sc.nextLine();
        System.out.print("Ataque: ");
        int ataqueTroll = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Fuerza: ");
        int fuerzaTroll = sc.nextInt();
        sc.nextLine(); 

        Mundo troll = new Troll(nombreTroll, vidaTroll, razaTroll, poderTroll, ataqueTroll, fuerzaTroll);

        // Elfo 
        System.out.println("\nPersonaje Elfo:");
        System.out.print("Nombre: ");
        String nombreElfo = sc.nextLine();
        System.out.print("Vida inicial: ");
        int vidaElfo = sc.nextInt();
        sc.nextLine();
        System.out.print("Especie: ");
        String razaElfo = sc.nextLine();
        System.out.print("Poder: ");
        String poderElfo = sc.nextLine();
        System.out.print("Ataque: ");
        int ataqueElfo = sc.nextInt();
        System.out.print("Intelecto: ");
        int intelectoElfo = sc.nextInt();
        sc.nextLine(); 

        Mundo elfo = new Elfo(nombreElfo, vidaElfo, razaElfo, poderElfo, ataqueElfo, intelectoElfo);

        
        System.out.println("\n ESTADO INICIAL DE LOS LUCHADORES \n");
        troll.mostrarInfo();
        elfo.mostrarInfo();

        
        System.out.println("COMIENZA LA BATALLA \n");
        troll.atacar(elfo);
        elfo.atacar(troll);

         
        System.out.println("ESTADO TRAS LOS ATAQUES \n");
        troll.mostrarInfo();
        elfo.mostrarInfo();

        
        System.out.println("ESTADO FINAL DE LOS LUCHADORES \n");
        troll.mostrarInfo();
        elfo.mostrarInfo();


        
        if (troll.getVida() > elfo.getVida()) {
            System.out.println("¡¡" +  troll.getNombre() + " gana la batalla!!");
        } else if (troll.getVida() < elfo.getVida()) {
            System.out.println("¡¡" + elfo.getNombre() + " gana la batalla!!");
        } else {
            System.out.println("¡¡Empate!!");
        }
        sc.close();
    }
}
