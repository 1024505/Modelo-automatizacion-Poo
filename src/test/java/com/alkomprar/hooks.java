package com.alkomprar;

import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;


public class hooks {

    @Before
    public void setupDriver() {
        // Configura automáticamente el ChromeDriver compatible
        WebDriverManager.chromedriver().setup();
    }

}
