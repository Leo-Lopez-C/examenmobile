package com.nttdata.screens;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class SauceCatalogScreen extends PageObject {

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Products']")
    private WebElement lblProductTitle;

    public boolean productosCargados() {
        waitFor(lblProductTitle);
        return lblProductTitle.isDisplayed();
    }

    public void seleccionarProducto(String nombreProducto) {
        // Usamos el XPath de la imagen que proporcionaste, pero dinámico por nombre
        String xpathImagen = "//android.widget.ImageView[@content-desc='" + nombreProducto + "']";

        try {
            element(By.xpath(xpathImagen)).click();
        } catch (Exception e) {
            // Si no está en pantalla, hacemos scroll hasta encontrar la imagen
            String scrollIntoProduct = "new UiScrollable(new UiSelector().scrollable(true))" +
                    ".scrollIntoView(new UiSelector().description(\"" + nombreProducto + "\"))";
            getDriver().findElement(io.appium.java_client.AppiumBy.androidUIAutomator(scrollIntoProduct)).click();
        }
    }
}