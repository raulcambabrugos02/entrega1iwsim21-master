package es.upm.etsisi.iwsim21.grupo5.poo.vista;

import java.util.Scanner;

public class VistaCLI {
    private final Scanner s = new Scanner(System.in);

    public void welcome() {
        System.out.println("Bienvenido al Gestor de Planes Sociales");
    }

    public void mostrarOpciones() {
        System.out.println("create-user:<<nombreUsuario>>;<<edad>>;<<movil>>;<<contraseña>>");
        System.out.println("login:<<nombreUsuario>>;<<contraseña>>");
        System.out.println("logout:");
        System.out.println("create-activity:<<tipo>>;<<nombre>>;<<descripcion>>;<<duracion>>;<<coste>>;<<aforo (opcional)>>");
        System.out.println("create-event:<<nombre>>;<<fecha yyyy-MM-ddTHH:mm>>;<<lugar>>;<<aforo (opcional)>>");
        System.out.println("delete-event:<<nombrePlan>>");
        System.out.println("add-activity-plan:<<idPlan>>;<<idActividad>>");
        System.out.println("list-events:fecha|puntuacion");
        System.out.println("list-events-subscribed:");
        System.out.println("join-event:<<idPlan>>");
        System.out.println("exit-event:<<idPlan>>");
        System.out.println("rate:<<puntuacion>>;<<idPlan>>");
        System.out.println("cost-event-subscribed:<<nombrePlan>>");
        System.out.println("search-activity-coste-aforo:<<coste>>;<<aforo>>");
        System.out.println("search-events-with-friend:<<nombre>>");
        System.out.println("search-events-before-date:<<fecha yyyy-MM-ddTHH:mm>>");
    }

    public String seleccionarOpcion() {
        return s.nextLine();
    }

    public void adios() {
        System.out.println("Adiós!");
    }

    public void
    mensajeSalida(String mensaje) {
        System.out.println(mensaje);
    }

}
