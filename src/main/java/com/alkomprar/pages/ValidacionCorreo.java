package com.alkomprar.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ValidacionCorreo extends PageObject {

    private By txtEmail = By.id("js-login-email");
    private By btnContinuar = By.xpath("//*[@id=\"alkostoSoftLoginForm\"]/div[1]/button");

    public By getTxtEmail() {
        return txtEmail;
    }

    public By getBtnContinuar() {
        return btnContinuar;
    }
}
