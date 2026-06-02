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

  #@nuevo
  Scenario: Validar que los elementos principales del login sean visibles
    Given que el usuario accede a la página web de Swag Labs
    When la página de login se carga correctamente
   Then el usuario debería visualizar el título Swag Labs en pantalla

  Scenario: Login fallido en Swag Labs

    Given que el usuario accede a la página web de Swag Labs1
    When el usuario ingresa credenciales incorrectas en el formulario de login
    Then el usuario debería visualizar un mensaje de error de autenticación
