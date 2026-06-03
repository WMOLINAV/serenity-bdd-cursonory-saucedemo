#Feature: Validación del login de Swag Labs
#Scenario: Validar que los elementos principales del login sean visibles
 #   Given que el usuario accede a la página de login de Swag Labs
  #  When el sistema carga correctamente el formulario de login
   # Then el usuario debería visualizar el título Swag Labs en pantalla
  #Scenario: Login fallido en https://www.saucedemo.com/
   # Given que el usuario abre la pagina Swag Labs para certificar acceso
    #When ingreso a la seccion login llena usuario y contrasena incorrectos y da clic en btn login
    #Then Procedo a visualizar el mensaje login incorrecto



Feature: Validación del login de Swag Labs


  Scenario: Validar que los elementos principales del login sean visibles
    Given que el usuario accede a la página web de Swag Labs
    When la página de login se carga correctamente
   Then el usuario debería visualizar el título Swag Labs en pantalla


  Scenario: Login fallido en Swag Labs

   Given que el usuario accede a la página web de Swag Labs1
    When el usuario ingresa credenciales incorrectas en el formulario de login
   Then el usuario debería visualizar un mensaje de error de autenticación

 #@nuevo
  Scenario: Login exitoso en Swag Labs
    Given que el usuario abre la página de Swag Labs
    When el usuario ingresa el usuario "standard_user" y contrasena "secret_sauce"
   Then el usuario debería visualizar el listado de productos

   #@nuevo

  Scenario Outline: Login con múltiples datos
    Given que el usuario abre la página de Swag Labs2
     When el usuario realiza el login con "<usuario>" y "<password>"
   Then el usuario debería visualizar el "<resultado>"

    Examples:
      | usuario        | password      | resultado         |
      | standard_user  | secret_sauce  | listado productos |
      | usuarioFalso   | incorrecto    | error             |
