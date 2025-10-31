package com.alkomprar.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class PerfilPage extends PageObject {
    public By getBtnperfil() {
        return btnperfil;
    }

    private By btnperfil = By.xpath("//*[@id=\"js-myaccount-header\"]/div[1]");
    private By lblTitulo = By.xpath("//*[@id=\"js-myaccount-header\"]/div[2]/div/div/div[2]/div[1]/div[1]/div[1]");

    public By getLblTitulo() {
        return lblTitulo;
    }
}
