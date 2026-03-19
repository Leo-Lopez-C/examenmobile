package com.nttdata.steps;

import com.nttdata.screens.SauceCatalogScreen;
import org.junit.Assert;

public class SauceLabsCatalogSteps {

    SauceCatalogScreen catalog;

    public void validarVentanaInicial() {
        Assert.assertTrue("No se cargó el título Products", catalog.productosCargados());
    }
}