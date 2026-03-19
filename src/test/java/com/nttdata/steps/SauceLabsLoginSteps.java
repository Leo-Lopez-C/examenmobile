package com.nttdata.steps;

import com.nttdata.screens.SauceLoginScreen;
import net.serenitybdd.annotations.Step;
import org.junit.Assert;

public class SauceLabsLoginSteps {

    SauceLoginScreen login;

    @Step("Ingresar usuario {0}")
    public void ingresoElUsuario(String usuario) {
        login.ingresarUsuario(usuario);
    }

    @Step("Ingresar clave {0}")
    public void ingresarClave(String clave) {
        login.ingresarClave(clave);
    }

    @Step("Hacer clic en el botón ingresar")
    public void ingresar() {
        login.ingresar();
    }

    @Step("Validar que estoy en la pantalla de login")
    public void validarPantallaLogin() {
        Assert.assertTrue(login.validarPantallaLogin());
    }
}