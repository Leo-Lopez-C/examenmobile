package com.nttdata.screens;

import io.appium.java_client.pagefactory.AndroidFindBy;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class ProductDetailsScreen extends PageObject {

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Increase item quantity']")
    private WebElement btnPlus;

    // Cambiamos a una búsqueda por texto que es más segura en esta pantalla
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add to cart'] | //android.view.ViewGroup[@content-desc='Tap to add product to cart']")
    private WebElement btnAddToCart;

    @AndroidFindBy(id = "com.saucelabs.mydemoapp.android:id/cartTV")
    private WebElement lblCarritoUnidades;

    public void setCantidad(int unidades) {
        if (unidades <= 1) return;
        waitFor(btnPlus);
        for (int i = 1; i < unidades; i++) {
            btnPlus.click();
        }
    }

    public void clickAddToCart() {
        // 1. Intentamos hacer un scroll pequeño hacia abajo por si el botón está oculto
        try {
            getDriver().findElement(io.appium.java_client.AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));
        } catch (Exception e) {
            // Si no puede hacer scroll, ignoramos y seguimos
        }

        // 2. Esperamos y hacemos clic
        waitFor(btnAddToCart).click();
    }

    public String getCarritoUnidades() {
        // Pequeña espera para que el número del carrito se actualice
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        return lblCarritoUnidades.getText();
    }
}