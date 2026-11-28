Feature: Gestion dinamica del carrito y validaciones en checkout

  Background: Usuario autenticado en el catalogo
    Given Se navega a la pagina de login
    When Se inicia sesion con las credenciales estandar

  Scenario: Agregar 3 productos, eliminar el de mayor precio y validar error en checkout
    When Se agregan 3 productos diferentes al carrito
    Then El contador del carrito debe mostrar "3"
    When Se elimina del carrito el producto de mayor precio
    Then El contador del carrito debe mostrar "2"
    When Se intenta continuar al checkout sin completar los datos requeridos
    Then Se verifica el mensaje de error en checkout "Error: First Name is required"