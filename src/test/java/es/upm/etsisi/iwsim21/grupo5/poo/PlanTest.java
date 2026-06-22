package es.upm.etsisi.iwsim21.grupo5.poo;

import es.upm.etsisi.iwsim21.grupo5.poo.controlador.CPlan;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.Actividad;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.Cine;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.Usuario;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.exceptions.planes.*;
import junit.framework.TestCase;

import java.time.LocalDateTime;


public class PlanTest extends TestCase {

    public void testConstruccionFechaMala() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        try {
            cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().minusHours(1), "Plaza Antón Martín", 10, juan);
            fail("Considera fecha pasada");
        } catch (PlanesAtributosException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testConstruccionCapacidadNegativa() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        try {
            cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", -10, juan);
            fail("Considera capacidad negativa");
        } catch (PlanesAtributosException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testPlanExistente() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        try {
            cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", 10, juan);
            cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", 10, juan);
            fail("Plan existente");
        } catch (PlanesExistenteException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testAgregarActividadIdInexistente() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", 10, juan);
        Actividad actividad = new Cine(1, "Cine clasico", "películas de cine de los 70", 120, 50);
        try {
            cPlanPrueba.agregarActividad(actividad, 20, juan);
            fail("Id de plan inexistente");
        } catch (PlanesAgregarActividadException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testAgregarActividadFechaPasada() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusSeconds(1), "Plaza Antón Martín", 10, juan);
        Actividad actividad = new Cine(1, "Cine clasico", "películas de cine de los 70", 120, 50);
        try {
            //hay que usar Thread.sleep para esperar 1 segundo y que asi pase la fecha del plan
            Thread.sleep(1000);
            cPlanPrueba.agregarActividad(actividad, 1, juan);
            fail("Se agrega una actividad a un plan que ya ha empezado");
        } catch (PlanesAgregarActividadException | InterruptedException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testAgregarActividadNoPropietario() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", 10, juan);
        Actividad actividad = new Cine(1, "Cine clasico", "películas de cine de los 70", 120, 50);
        Usuario otro = new Usuario(1, "Otro", 24, "6000000", "98213l");
        try {
            cPlanPrueba.agregarActividad(actividad, 1, otro);
            fail("Se puede agregar una actividad sin ser propietario");
        } catch (PlanesAgregarActividadException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testAgregarActividadContenida() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", 10, juan);
        Actividad actividad = new Cine(1, "Cine clasico", "películas de cine de los 70", 120, 50);
        try {
            cPlanPrueba.agregarActividad(actividad, 1, juan);
            cPlanPrueba.agregarActividad(actividad, 1, juan);
            fail("Se puede agregar una actividad a un plan varias veces");
        } catch (PlanesAgregarActividadException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testAgregarActividadCapacidadInsuficiente() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", juan);
        Actividad actividad = new Cine(1, "Cine clasico", "películas de cine de los 70", 120, 50, 20);
        Actividad actividad2 = new Actividad(2, "Paseo", "paseo en el parque", 45, 0, 30);
        try {
            cPlanPrueba.agregarActividad(actividad, 1, juan);
            cPlanPrueba.agregarActividad(actividad2, 1, juan);
            fail("Se puede agregar una actividad a una plan que no tiene suficiente capacidad");
        } catch (PlanesAgregarActividadException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testTiempoTotal() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", juan);
        Actividad actividad = new Cine(1, "Cine clasico", "películas de cine de los 70", 120, 50, 50);
        Actividad actividad2 = new Actividad(2, "Paseo", "paseo en el parque", 45, 0, 30);
        cPlanPrueba.agregarActividad(actividad, 1, juan);
        cPlanPrueba.agregarActividad(actividad2, 1, juan);
        assertEquals(120 + 20 + 45, cPlanPrueba.calcularTiempoTotal(cPlanPrueba.getPlan(1)));
    }

    public void testCoste() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", juan);
        Actividad actividad = new Cine(1, "Cine clasico", "películas de cine de los 70", 120, 50, 50);
        Actividad actividad2 = new Actividad(2, "Paseo", "paseo en el parque", 45, 10, 30);
        cPlanPrueba.agregarActividad(actividad, 1, juan);
        cPlanPrueba.agregarActividad(actividad2, 1, juan);
        double coste1 = actividad.getCoste() * 0.5;
        double coste2 = actividad2.getCoste();
        assertEquals(coste1 + coste2, cPlanPrueba.calcularCosteParticipante("Dia de cine", juan));
    }

    public void testUnirsePlanIdInexistente() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", juan);
        try {
            cPlanPrueba.unirseAPlan(10, juan);
            fail("Se puede unir a un plan cuyo id no existe");
        } catch (PlanesUnirseException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testUnirsePlanFechaPasada() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusSeconds(1), "Plaza Antón Martín", juan);
        try {
            //hay que usar Thread.sleep para esperar 1 segundo y que asi pase la fecha del plan
            Thread.sleep(1000);
            cPlanPrueba.unirseAPlan(1, juan);
            fail("Se puede unir a un plan cuya fecha ya ha pasado");
        } catch (PlanesUnirseException | InterruptedException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testUnirsePlanVariasVeces() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", juan);
        try {
            cPlanPrueba.unirseAPlan(1, juan);
            cPlanPrueba.unirseAPlan(1, juan);
            fail("Se puede unir a un plan varias veces");
        } catch (PlanesUnirseException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testUnirsePlanSinCapacidad() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", 1, juan);
        Usuario otro = new Usuario(1, "Otro", 24, "6000000", "98213l");
        try {
            cPlanPrueba.unirseAPlan(1, juan);
            cPlanPrueba.unirseAPlan(1, otro);
            fail("Se puede unir a un plan sin capacidad");
        } catch (PlanesUnirseException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testCalificacionNoParticipado() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusHours(10), "Plaza Antón Martín", 10, juan);
        juan.suscribirPlan(cPlanPrueba.getPlan(1));
        try {
            cPlanPrueba.agregarCalificacion(10, 1, juan);
            fail("El usuario puede puntuar un plan sin haber participado");
        } catch (PlanesAgregarCalificacionException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testCalificacionAgregada() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanConCapacidad("Dia de cine", LocalDateTime.now().plusSeconds(1), "Plaza Antón Martín", 10, juan);
        juan.suscribirPlan(cPlanPrueba.getPlan(1));
        try {
            //hay que usar Thread.sleep para esperar 1 segundo y que asi pase la fecha del plan para poder puntuarlo
            Thread.sleep(1000);
            cPlanPrueba.agregarCalificacion(10, 1, juan);
            cPlanPrueba.agregarCalificacion(5, 1, juan);
            fail("El usuario puede puntuar un plan varias veces");
        } catch (PlanesAgregarCalificacionException | InterruptedException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testAbandonarPlanIdInexistente() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", juan);
        try {
            cPlanPrueba.abandonarPlan(10, juan);
            fail("Se puede abandonar un plan cuyo id no existe");
        } catch (PlanesAbandonarPlanException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testAbandonarPlanFechaPasada() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusSeconds(1), "Plaza Antón Martín", juan);
        cPlanPrueba.unirseAPlan(1, juan);
        try {
            //hay que usar Thread.sleep para esperar 1 segundo y que asi pase la fecha del plan
            Thread.sleep(1000);
            cPlanPrueba.abandonarPlan(1, juan);
            fail("Se puede unir a un plan cuya fecha ya ha pasado");
        } catch (PlanesAbandonarPlanException | InterruptedException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testAbandonarPlanUsuarioNoContenido() {
        CPlan cPlanPrueba = new CPlan();
        Usuario juan = new Usuario(1, "Juan", 19, "690452886", "123");
        cPlanPrueba.crearPlanIlimitado("Dia de cine", LocalDateTime.now().plusHours(1), "Plaza Antón Martín", juan);
        try {
            cPlanPrueba.abandonarPlan(1, juan);
            fail("Se puede abandonar un plan sin haberse unido previamente");
        } catch (PlanesAbandonarPlanException e) {
            System.out.print(e.getMessage());
        }
    }

}
