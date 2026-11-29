package com.ceiba.qa.steps;

import com.ceiba.qa.pages.CartPage;
import com.ceiba.qa.pages.CheckoutPage;
import com.ceiba.qa.pages.InventoryPage;
import com.ceiba.qa.utils.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Assertions;

import java.math.BigDecimal;
import java.util.List;

public class CompraSteps {
    private static final Logger logger = LogManager.getLogger(CompraSteps.class);
    private final InventoryPage inventoryPage;
    private final CheckoutPage checkoutPage;
    private final CartPage cartPage;

    public CompraSteps() {
        this.inventoryPage = new InventoryPage(DriverManager.getDriver());
        this.checkoutPage = new CheckoutPage(DriverManager.getDriver());
        this.cartPage = new CartPage(DriverManager.getDriver());
    }

    @When("Se ordena el catalogo por {string}")
    public void ordenarCatalogo(String criterioOrden) {
        logger.info("Ordenando el catalogo por: {}", criterioOrden);
        inventoryPage.sortByVisibleText(criterioOrden);

    }

    @Then("Se verifica que los productos esten ordenados de menor a mayor precio")
    public void verificarOrdenMenorMayor() {
        List<Double> precios = inventoryPage.getAllProductPrices();
        logger.info("Verificando orden ascendente de precios: {}", precios);
        for (int i = 0; i < precios.size() - 1; i++) {
            Assertions.assertTrue(precios.get(i) <= precios.get(i + 1), "El catalogo no esta ordenado ascendentemente: " + precios.get(i) + " > " + precios.get(i + 1));
        }
    }

    @Then("Se verifica que los productos esten ordenados de mayor a mayor menor")
    public void verificarOrdenMayorMenor() {
        List<Double> precios = inventoryPage.getAllProductPrices();
        logger.info("Verificando orden descendente de precios: {}", precios);
        for (int i = 0; i < precios.size() - 1; i++) {
            Assertions.assertTrue(precios.get(i) >= precios.get(i + 1), "El catalogo no esta ordenado descendente: " + precios.get(i) + " < " + precios.get(i + 1));
        }
    }

    @When("Se agrega al carrito el producto de menor precio")
    public void agregarProductoMenorPrecio() {
        double precioMenor = inventoryPage.addCheapestProduct();
        logger.info("Producto de menor precio agregado al carrito: ${}", precioMenor);

    }

    @Then("El contador del carrito debe mostrar {string}")
    public void verificarContadorCarrito(String cantidadEsperada) {
        String cantidadActual = inventoryPage.getCartBadgeText();
        logger.info("Verificando contador del carrito. Esperado: {} | Actual: {}", cantidadEsperada, cantidadActual);
        Assertions.assertEquals(cantidadEsperada, cantidadActual);
    }

    @When("Se agrega al carrito el producto de mayor precio")
    public void agregarProductoMayorPrecio() {
        double precioMayor = inventoryPage.addMostExpensiveProduct();
        logger.info("Producto de mayor precio agregado al carrito: ${}", precioMayor);
    }

    @When("Se procede al checkout con nombre {string}, apellido {string} y codigo postal {string}")
    public void ProcederCheckout(String nombre, String apellido, String codigoPostal) {
        logger.info("Ingresando al carrito y avanzando a checkout");
        cartPage.openCart();
        cartPage.clickCheckout();
        logger.info("Completando datos de checkout: {} {} - CP: {}", nombre, apellido, codigoPostal);
        checkoutPage.fillCustomerInformation(nombre, apellido, codigoPostal);
        checkoutPage.clickContinue();
    }

    @Then("Se verifica que la suma de subtotal e impuesto sea igual al total")
    public void verificarFormulaTotal() {
        BigDecimal subtotal = checkoutPage.getSubtotal();
        BigDecimal impuesto = checkoutPage.getTax();
        BigDecimal totalCalculado = subtotal.add(impuesto);
        BigDecimal totalPantalla = checkoutPage.getTotal();

        logger.info("Verificando formula: Subtotal (${}) + Impuesto (${}) = Calculado (${}) | Pantalla (${})",
                subtotal, impuesto, totalCalculado, totalPantalla);
        Assertions.assertEquals(totalPantalla, totalCalculado,
                "La suma de subtotal e impuesto no coincide con el total mostrado");
    }

    @When("Se finaliza la compra")
    public void finalizarCompra() {
        logger.info("Finalizando la orden de compra");
        checkoutPage.clickFinish();
    }

    @Then("Se verifica el mensaje de confirmacion {string}")
    public void verificarConfirmacionCompra(String mensajeEsperado) {
        String mensajeActual = checkoutPage.getConfirmationMessage();
        logger.info("Verificando confirmacion de compra. Esperado: '{}' | Actual: '{}'",
                mensajeEsperado, mensajeActual);
        Assertions.assertEquals(mensajeEsperado, mensajeActual);
    }

    @When("Se agregan {int} productos diferentes al carrito")
    public void agregarProductosDiferentes(int cantidad) {
        logger.info("Agregando {} productos diferentes al carrito", cantidad);
        inventoryPage.addDifferentProducts(cantidad);

    }

    @When("Se elimina del carrito el producto de mayor precio")
    public void elimnarProductoMayorPrecioDelCarrito() {
        cartPage.openCart();
        double precioEliminado = cartPage.removeMostExpensiveProductFromCart();
        logger.info("Producto de mayor precio eliminado del carrito: ${}", precioEliminado);
    }

    @When("Se intenta continuar al checkout sin completar los datos requeridos")
    public void intentarContinuarCheckoutSinDatos() {
        logger.info("Haciendo clic en Checkout e intentando continuar sin llenar el formulario");
        cartPage.clickCheckout();
        checkoutPage.clickContinue();
    }

    @Then("Se verifica el mensaje de error en checkout {string}")
    public void seVerificaElMensajeDeErrorEnCheckout(String mensajeEsperado) {
        String mensajeActual = checkoutPage.getErrorMessage();
        logger.info("Validando mensaje de error en checkout. Esperado: '{}' | Actual: '{}'",
                mensajeEsperado, mensajeActual);
        Assertions.assertEquals(mensajeEsperado, mensajeActual);


    }
}
