import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class menu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();
        Queue<Cliente> Cola = new LinkedList<>();
        Queue<Cliente> Atendidos = new LinkedList<>();
        boolean bandera = true;

        while (bandera) {
            System.out.println("\n BIENVENIDO QUE DESEA HACER");
            System.out.println("1. llenar cola");
            System.out.println("2. Mostar pacientes en espera o atendidos");
            System.out.println("3. Atender clientes: ");
            System.out.println("4. Mostar siguiente cliente ");
            System.out.println("5. Mostar clientes en espera: ");
            System.out.println("6. salir");
            System.out.println();
            int opt = sc.nextInt();

            switch (opt) {
                case 1:
                    Cola = m.Llenar(Cola);
                    break;
                case 2:
                    m.Mostrar(Cola, Atendidos);
                    break;
                case 3:
                    Cola = m.Atender(Cola, Atendidos);
                    break;
                case 4:
                    Cola = m.Siguiente(Cola);
                    break;
                case 5:
                    m.EnEspera(Cola);
                    break;
                case 6:
                    System.out.println("hasta luego");
                    bandera = false;
                    break;
                default:
                    System.out.println("Opcion no implementada");
            }
        }
    }

}
