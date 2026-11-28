package com.ceiba.qa.steps;

import com.ceiba.qa.pages.InventoryPage;
import com.ceiba.qa.utils.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;

import java.util.List;

public class CompraSteps {
    private static final Logger logger = LogManager.getLogger(CompraSteps.class);
    private InventoryPage inventoryPage;

    @When("Se ordena el catalogo por {string}")
    public void ordenarCatalogo(String criterioOrden) {
        inventoryPage = new InventoryPage(DriverManager.getDriver());
        logger.info("Ordenando el catalogo por: {}", criterioOrden);
        inventoryPage.sortByVisibleText(criterioOrden);

    }

    @Then("Se verifica que los productos esten ordenados de menor a mayor precio")
    public void verificarOrdenMenorMayor() {
        List<Double> precios = inventoryPage.getAllProductPrices();
        logger.info("Validando orden ascendente de precios: {}", precios);
        for (int i = 0; i < precios.size() - 1; i++) {
            Assertions.assertTrue(precios.get(i) <= precios.get(i + 1), "El catalogo no esta ordenado ascendentemente: " + precios.get(i) + " > " + precios.get(i + 1));
        }
    }
}
