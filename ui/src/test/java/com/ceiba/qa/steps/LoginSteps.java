package com.ceiba.qa.steps;

import com.ceiba.qa.pages.LoginPage;
import com.ceiba.qa.utils.ConfigReader;
import com.ceiba.qa.utils.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;


public class LoginSteps {
    private static final Logger logger = LogManager.getLogger(LoginSteps.class);
    private final LoginPage loginPage;

    public LoginSteps() {
        this.loginPage = new LoginPage(DriverManager.getDriver());
    }

    @Given("Se navega a la pagina de login")
    public void navegarPaginaLogin() {
        String url = ConfigReader.get("base.url");
        logger.info("Navegando a la URL: {}", url);
        DriverManager.getDriver().get(url);
    }

    @When("Se inicia sesion con las credenciales estandar")
    public void iniciarSesionEstandar() {
        String user = ConfigReader.get("standard.user");
        String password = ConfigReader.get("standard.password");
        logger.info("Iniciando sesion con el usuario: {}", user);
        loginPage.login(user, password);
    }

    @Then("Se verifica que el titulo sea {string}")
    public void verificarTitulo(String tituloEsperado) {
        String tituloActual = loginPage.getTitle();
        logger.info("Verificando titulo. Esperado: '{}'  | Actual: '{}'", tituloEsperado, tituloActual);
        Assertions.assertEquals(tituloEsperado, tituloActual);
    }

}
