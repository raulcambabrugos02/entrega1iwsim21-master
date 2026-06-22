package es.upm.etsisi.iwsim21.grupo5.poo;

import es.upm.etsisi.iwsim21.grupo5.poo.controlador.CUsuario;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.exceptions.usuarios.UsuarioEdadNegativaException;
import es.upm.etsisi.iwsim21.grupo5.poo.modelo.exceptions.usuarios.UsuarioExistenteException;
import junit.framework.TestCase;

public class UsuarioTest extends TestCase {
    public void testEdadNegativa() {
        CUsuario cUsuarioPrueba = new CUsuario();
        try {
            cUsuarioPrueba.registrarUsuario("Juan", -1, "649293845", "123");
            fail("Edad negativa");
        } catch (UsuarioEdadNegativaException e) {
            System.out.print(e.getMessage());
        }
    }

    public void testUsuarioExistente() {
        CUsuario cUsuarioPrueba = new CUsuario();
        try {
            cUsuarioPrueba.registrarUsuario("Juan", 19, "649293845", "123");
            cUsuarioPrueba.registrarUsuario("Juan", 19, "649293845", "123");
            fail("Usuario ya existente");
        } catch (UsuarioExistenteException e) {
            System.out.print(e.getMessage());
        }
    }
}
