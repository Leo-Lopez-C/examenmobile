package com.nttdata.stepsdefinitions;

import com.nttdata.steps.SauceLabsCatalogSteps;
import com.nttdata.steps.SauceShoppingSteps;
import com.nttdata.steps.SauceLabsLoginSteps; // Corregido typo Suace -> Sauce
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class SauceLabsStepDef {

    @Steps
    SauceLabsLoginSteps login;
    @Steps
    SauceLabsCatalogSteps catalogSteps;
    @Steps
    SauceShoppingSteps shopping;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaAplicacionDeSauceLabs() {
        // Por lo general no requiere código si la app abre sola por el driver
    }

    @And("valido que carguen correctamente los productos en la galería")
    public void validoQueCarguenCorrectamenteLosProductosEnLaGaleria() {
        shopping.validarGaleria();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregoUNIDADESDelSiguienteProducto(int unidades, String producto) {
        shopping.agregarProducto(producto, unidades);
    }

    @Then("valido el carrito de compra actualice correctamente con {int}")
    public void validoElCarritoDeCompraActualiceCorrectamente(int unidades) {
        shopping.validarCarrito(unidades);
    }

    // Métodos de Login (por si el feature los pide después)
    @When("inicio sesión con mi usuario {string} y clave {string}")
    public void inicioSesiónConMiUsuarioYClave(String username, String password) {
        login.ingresoElUsuario(username);
        login.ingresarClave(password);
        login.ingresar();
    }

    @Then("valido que el inicio de session es exitoso")
    public void validoQueElInicioDeSessionEsExitoso() {
        catalogSteps.validarVentanaInicial();
    }
}