import java.util.Queue;
import java.util.Scanner;

public class metodos {

    Scanner sc = new Scanner(System.in);


    public Queue<Cliente> Llenar(Queue<Cliente> c) {

        boolean bandera = true;

        while (bandera) {
            Cliente o = new Cliente();

            System.out.println("Ingrese la ID del cliente: ");
            o.setID(sc.nextInt());
            System.out.println("Ingrese el nombre del cliente: ");
            o.setNombre(sc.next());
            System.out.println("Ingrese el tipo de la consulta: ");
            o.setTiposervicio(sc.next());
            System.out.println("Ingrese la hora del servicio: ");
            o.setHora(sc.next());

            o.setEstado(false);

            c.offer(o);

            System.out.println("Si desea agregar mas clientes ingrese 1 de lo contrario 2");
            int opt = sc.nextInt();

            if (opt > 1) {
                bandera = false;
            }
        }
        return c;
    }


     public Queue<Cliente> Atender(Queue<Cliente> c, Queue<Cliente> aten) {

        if(!c.isEmpty()){
            c.peek().setEstado(true);
            aten.offer(c.remove());
            System.out.println("\n Cliente atendido correctamente");
        }
        return c;
     }

     public void Mostar(Queue<Cliente> c, Queue<Cliente> aten) {

        System.out.println("Clientes en espera");
        for (Cliente o : c) {
                System.out.println("ID: " + o.getID());
                System.out.println("Nombre: " + o.getNombre());
                System.out.println("Consulta: " + o.getTiposervicio());
                System.out.println("Hora: " + o.getHora());
                System.out.println();

            
        }

        System.out.println("Clientes atendidos");
        for (Cliente o : aten) {
                System.out.println("ID: " + o.getID());
                System.out.println("Nombre: " + o.getNombre());
                System.out.println("Consulta: " + o.getTiposervicio());
                System.out.println("Hora: " + o.getHora());
                System.out.println();
            
        }
    }



    public Queue<Cliente> Siguiente(Queue<Cliente> c) {

        if (!c.isEmpty()) {
            System.out.println("ID: " + c.peek().getID());
            System.out.println("Nombre " + c.peek().getNombre());
        } else {
            System.out.println("Todos los clientes fueron atendidos");
        }
        return c;
    }

    public void EnEspera(Queue<Cliente> c) {

        if (c.isEmpty()) {
            System.out.println("No hay clientes en espera");
        } else {
            for (Cliente o : c) {
                if (!o.isEstado()) {
                    System.out.println("ID: " + o.getID());
                    System.out.println("Nombre: " + o.getNombre());
                    System.out.println("Consulta: " + o.getTiposervicio());
                    System.out.println("Hora: " + o.getHora());
                    System.out.println();
                }
            }
        }
    }
    
}
