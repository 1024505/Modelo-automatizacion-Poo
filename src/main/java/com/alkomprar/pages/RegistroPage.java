package com.alkomprar.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class RegistroPage extends PageObject {

    private By txtNombre = By.xpath("//*[@id=\"register.firstName\"]");
    private By txtApellido = By.xpath("//*[@id=\"register.lastName\"]");
    private By txtNumero = By.xpath("//*[@id=\"register.mobileNumber\"]");
    private By chAutorizar = By.xpath("//*[@id=\"alkostoRegisterForm\"]/div[5]/label");
    private By btnRegistrar = By.xpath("//*[@id=\"alkostoRegisterForm\"]/div[6]/button");


    public By getTxtNombre() {
        return txtNombre;
    }

    public By getTxtApellido() {
        return txtApellido;
    }

    public By getTxtNumero() {
        return txtNumero;
    }

    public By getChAutorizar() {
        return chAutorizar;
    }

    public By getBtnRegistrar() {
        return btnRegistrar;
    }

}
