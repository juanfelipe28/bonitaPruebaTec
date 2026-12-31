Feature: Test BonBonita.com V1


  Scenario Outline: Actualizar datos
    Given Dado que el Cliente BonBonite inicio sesión con tipo de documento "<Tipo doc>" con número "<documento>"
    When ingrese su contraseña "<contrasena>"
    Then se debe validar el direccionamiento correcto a la pagina de perfil de usuario

    When el Cliente BonBonite actualice su correo a "<correo>" y genero a "<Genero>"
    Then se debe validar que los cambios sean exitosos

    Examples:
      |Tipo doc | documento  | contrasena | correo | Genero |
      | TI | 458222 | Pdrueba@2026* | fnose@ymail.com | Otro |



