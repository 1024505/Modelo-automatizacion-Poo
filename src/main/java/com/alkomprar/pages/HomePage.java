package com.alkomprar.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class HomePage extends PageObject {

    private By btncookies = By.xpath("//*[@id=\"js-cookie-notification\"]/div[2]/button");
    private By btnMicuenta = By.xpath("//*[@id=\"js-myaccount-header\"]/div[1]");
    public By getBtnMicuenta() {
        return btnMicuenta;
    }

    public By getBtncookies() {
        return btncookies;
    }
}
