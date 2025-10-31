package com.alkomprar.stepDefinitions;

import com.alkomprar.pages.RegistroPage;
import com.alkomprar.steps.CorreoSteps;
import com.alkomprar.steps.HomeSteps;
import com.alkomprar.steps.PerfilSteps;
import com.alkomprar.steps.RegistroSteps;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.es.*;
import net.thucydides.core.annotations.Steps;

public class RegistroStepDefinitions {

    @Steps
    HomeSteps homeSteps;
    @Steps
    CorreoSteps correo;
    @Steps
    RegistroSteps registro;

    @Steps
    PerfilSteps perfil;

    @Dado("que el usuario abre la pagina de alkomprar")
    public void queElUsuarioAbreLaPaginaDeAlkomprar() {

        homeSteps.abrirNavegador();
        homeSteps.darClicVentanaEmergente();
    }

    @Dado("pulsa el boton de mi cuenta")
    public void pulsaElBotonDeMiCuenta() {
        homeSteps.darClicCuenta();

    }

    @Cuando("el suario ingresa el correo registrado")
    public void elSuarioIngresaElCorreoRegistrado(DataTable dataTable){
        correo.ingresarCorreo(dataTable);
        correo.DarClicContinuar();
        registro.ingresarDatos(dataTable);
        registro.autorizarYRegistrar();

    }

    @Entonces("vera el panel de perfil de usuario")
    public void veraElPanelDePerfilDeUsuario() {
        perfil.validarRegistro();
    }

}
