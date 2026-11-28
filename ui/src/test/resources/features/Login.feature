Feature: Login

  Background: Navegar
    Given Se navega a la pagina de login

  Scenario: Ingresar exitosamente con usuario standard_user
    When Se inicia sesion con las credenciales estandar
    Then Se verifica que el titulo sea "Products"
