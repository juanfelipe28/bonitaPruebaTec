Feature: Test BonBonita.com V1


  Scenario Outline: Login Clientes
    Given Dado que el Cliente BonBonite inicio sesión con tipo de documento "<Tipo doc>" con número "<documento>"
    When ingrese su contraseña "<contrasena>"
    Then se debe validar el direccionamiento correcto a la pagina de perfil de usuario

    Examples:
      |Tipo doc | documento  | contrasena |
      | TI | 458222 | Pdrueba@2026* |


