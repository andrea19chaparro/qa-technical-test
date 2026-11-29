Feature: Flujos de compra y carrito en SauceDemo

  Background: Usuario autenticado en el catalogo
    Given Se navega a la pagina de login
    When Se inicia sesion con las credenciales estandar

  Scenario: Seleccion dinamica por precio y validacion de compra
    When Se ordena el catalogo por "Price (low to high)"
    Then Se verifica que los productos esten ordenados de menor a mayor precio
    #When Se ordena el catalogo por "Price (high to low)"
    #Then Se verifica que los productos esten ordenados de mayor a mayor menor
    When Se agrega al carrito el producto de menor precio
    Then El contador del carrito debe mostrar "1"
    When Se agrega al carrito el producto de mayor precio
    Then El contador del carrito debe mostrar "2"
    When Se procede al checkout con nombre "Andrea", apellido "Chaparro" y codigo postal "150680"
    Then Se verifica que la suma de subtotal e impuesto sea igual al total
    When Se finaliza la compra
    Then Se verifica el mensaje de confirmacion "Thank you for your order!"
