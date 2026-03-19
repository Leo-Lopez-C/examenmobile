package com.nttdata.steps;

import com.nttdata.screens.SauceCatalogScreen;
import com.nttdata.screens.ProductDetailsScreen;
import org.junit.Assert;

public class SauceShoppingSteps {

    SauceCatalogScreen catalog;
    ProductDetailsScreen detail;

    public void validarGaleria() {
        Assert.assertTrue("La galería no cargó correctamente", catalog.productosCargados());
    }

    public void agregarProducto(String producto, int unidades) {
        catalog.seleccionarProducto(producto);
        detail.setCantidad(unidades);
        detail.clickAddToCart();
    }

    public void validarCarrito(int unidadesEsperadas) {
        String textoCarrito = detail.getCarritoUnidades();
        Assert.assertEquals("El número en el carrito no coincide", String.valueOf(unidadesEsperadas), textoCarrito);
    }
}