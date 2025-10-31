package com.alkomprar.steps;

import com.alkomprar.pages.PerfilPage;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;
import org.junit.Assert;

public class PerfilSteps {
    @Page
    PerfilPage perfil;

    @Step("Validar registro exitoso")
    public void validarRegistro() {

        perfil.getDriver().findElement(perfil.getBtnperfil()).click();

        Assert.assertTrue(
                perfil.getDriver().findElement(perfil.getLblTitulo()).isDisplayed()
        );
    }

}
