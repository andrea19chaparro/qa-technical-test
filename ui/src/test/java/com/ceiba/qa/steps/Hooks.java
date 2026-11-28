package com.ceiba.qa.steps;

import com.ceiba.qa.utils.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {
    @AfterStep
    public void afterStep(Scenario scenario) {
        if (DriverManager.getDriver() != null) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Paso ejecutado");
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        DriverManager.quitDriver();
    }
}
