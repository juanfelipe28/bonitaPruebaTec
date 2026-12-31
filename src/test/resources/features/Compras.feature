Feature: Test BonBonita.com V1

  @Test

  Scenario Outline: Actualizar datos
    Given Dado que el Cliente BonBonite inicio sesión con tipo de documento "<Tipo doc>" con número "<documento>"
    When ingrese su contraseña "<contrasena>"
    Then se debe validar el direccionamiento correcto a la pagina de perfil de usuario

    When Cliente BonBonite desea comprar zapatos talla "<talla>"
    And Completa el formulario de compra, direccion: "<direccion>", departamento: "<departamento>", ciudad: "<ciudad>", telefono: "<telefono>"

    Examples:
      |Tipo doc | documento  | contrasena    | talla | direccion | departamento | ciudad | telefono
      | CE      | 4582222   | Pdrueba@2026* | 37    | manzana4 casa 6  | tolima| espinal | 3214569874



