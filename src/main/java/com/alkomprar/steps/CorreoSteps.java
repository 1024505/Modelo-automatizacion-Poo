package com.alkomprar.steps;

import com.alkomprar.pages.ValidacionCorreo;
import com.alkomprar.utils.Excel;
import io.cucumber.datatable.DataTable;
import net.thucydides.core.annotations.Step;
import org.fluentlenium.core.annotation.Page;

import java.util.Map;

public class CorreoSteps {
    private static final String EXCEL_PATH = "src/test/resources/Data/RegistroAlcomprar.xlsx";
    @Page
    ValidacionCorreo correo;

    @Page
    ValidacionCorreo btncontinuar;

    @Step("Ingresar correo")
    public void ingresarCorreo(DataTable dataTable) {
        //de esta manera llaamos los datos desde el feature
//correo.getDriver().findElement(correo.getTxtEmail()).sendKeys(dataTable.asLists().get(1).get(0));

        Excel excel = new Excel(EXCEL_PATH);

        try {
            Map<String, String> primerRegistro = excel.getDataAsMap().get(0);
            String email = primerRegistro.get("Correo");

            if (email == null || email.isEmpty()) {
                throw new RuntimeException("Campo 'correo' no encontrado en el Excel");
            }

            correo.getDriver().findElement(correo.getTxtEmail()).sendKeys(email);
            System.out.println("✓ Correo ingresado: " + email);

        } finally {
            excel.close();
        }
    }

    @Step("Dar clic en el boton continuar")

    public void DarClicContinuar() {

        correo.getDriver().findElement(correo.getBtnContinuar()).click();
    }

}
