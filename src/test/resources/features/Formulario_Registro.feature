Feature: Test BonBonita.com V1


  Scenario Outline: Registrar correctamente un cliente
    Given Dado que el Cliente BonBonite ingresa a la pagina bon-bonite.com
    When Ingrese a realizar su registro con documento "<documento>", nombre "<nombre>", apellido "<apellido>", correo "<correo>", contraseña "<contrasena>" y confirmacion "<confirmacion>"
    Then se debe validar el direccionamiento correcto a la pagina de perfil de usuario

    Examples:
      | documento  | nombre | apellido | correo                  | contrasena   | confirmacion |
      | 4582222 | juanaaas | feirie    | fdfdfs33dd2@gmail.com      | Pdrueba@2026* | Pdrueba@2026* |
      #| 1000000002 | Carlos | Garcia   | carlos@example.com      | Prueba@2026* | Prueba@2026* |
      #| 1000000003 | Andres | Lopez    | andres@example.com      | Prueba@2026* | Prueba@2026* |



