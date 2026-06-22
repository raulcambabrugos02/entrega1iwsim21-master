package es.upm.etsisi.iwsim21.grupo5.poo;

import es.upm.etsisi.iwsim21.grupo5.poo.controlador.CActividad;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.exceptions.actividades.ActividadesAtributosIncorrectosException;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.exceptions.actividades.ActividadesExistenteException;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.exceptions.actividades.ActividadesTipoException;
import junit.framework.TestCase;

public class ActividadTest extends TestCase {

    public void testConstruccionDuracionNegativa() {
        CActividad cActividadPrueba = new CActividad();
        try {
            cActividadPrueba.crearActividadAforoLimitado("Cinema", "Cine clasico", "películas de cine de los 70 ", -45, 5, 20);
            fail("Considera duracion negativa");
        } catch (ActividadesAtributosIncorrectosException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testConstruccionCosteNegativo() {
        CActividad cActividadPrueba = new CActividad();
        try {
            cActividadPrueba.crearActividadAforoLimitado("Generic", "Paseo", "paseo en el parque", 45, -5, 20);
            fail("Considera coste negativo");
        } catch (ActividadesAtributosIncorrectosException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testConstruccionAforoNegativo() {
        CActividad cActividadPrueba = new CActividad();
        try {
            cActividadPrueba.crearActividadAforoLimitado("Theatre", "Teatro Amateur", "teatro de verano", 45, 5, -20);
            fail("Considera aforo negativo");
        } catch (ActividadesAtributosIncorrectosException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testActividadesExistentes() {
        CActividad cActividadPrueba = new CActividad();
        try {
            cActividadPrueba.crearActividadAforoLimitado("Cinema", "Cine clásico", "Películas históricas premiadas", 120, 10, 30);
            cActividadPrueba.crearActividadAforoLimitado("Cinema", "Cine clásico", "Películas históricas premiadas", 120, 10, 30);
            fail("Actividad existente");
        } catch (ActividadesExistenteException e) {
            System.out.print(e.getMessage());
        }
    }


    public void testConstruccionTipoIncorrecto() {
        CActividad cActividadPrueba = new CActividad();
        try {
            cActividadPrueba.crearActividadAforoLimitado("Madrid", "Paseo", " ", 45, 5, 20);
            fail("Considera Tipo de actividad incorrectos");
        } catch (ActividadesTipoException e) {
            System.out.print(e.getMessage());
        }
    }

}
