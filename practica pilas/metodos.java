import java.util.Scanner;
import java.util.Stack;

public class metodos {

    Scanner sc = new Scanner(System.in);

    public Stack<pagina> Agregar(Stack<pagina> p) {
        boolean seguir = true;

        while (seguir) {
            pagina o = new pagina();

            System.out.println("Ingrese el URL");
            o.setURL(sc.next());
            System.out.println("Ingrese el nombre");
            o.setTitulo(sc.next());
            System.out.println("Ingrese la fecha");
            o.setFecha(sc.next());
            p.push(o);

            System.out.println("si desea agregar otra pagina ingrese 1 de lo contrario ingrese otro numero");
            int opt = sc.nextInt();
            if (opt > 1) {
                seguir = false;
            }
        }
        return p;
    }

    public Stack<pagina> Retroceder(Stack<pagina> p) {

        if (!p.isEmpty()) {
            System.out.println("\n La pagina eliminada fue " + p.peek().getTitulo());
            p.pop();
        }

        if (!p.isEmpty()) {
            System.out.println("La pagina anteriror es: ");
            System.out.println("URL" + p.peek().getURL());
            System.out.println("Titulo" + p.peek().getTitulo());
        } else {
            System.out.println("Sin historial");
        }
        return p;
    }

    public void Mostrar(Stack<pagina> p) {
        for (pagina o : p) {
            System.out.println("URL " + o.getURL());
            System.out.println("Titulo " + o.getTitulo());
            System.out.println("Fecha " + o.getFecha());
            System.out.println();
        }
    }

}
