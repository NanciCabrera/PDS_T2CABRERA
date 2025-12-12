Feature: Funcionalidad del Formulario de Práctica en DemoQA

  Como usuario de la web DemoQA
  Quiero registrar mis datos en el formulario de práctica
  Para validar que la aplicación procesa la información correctamente

  Scenario: Registro exitoso con campos obligatorios
    Given el usuario navega a la pagina de formulario de practica
    When ingresa su nombre "Juan" y apellido "Perez"
    And selecciona el genero Masculino
    And ingresa su numero movil "9876543210"
    And hace clic en el boton Submit
    Then deberia ver el modal de confirmacion con el titulo "Thanks for submitting the form"

  Scenario: Registro con campos adicionales
    Given el usuario navega a la pagina de formulario de practica
    When ingresa su nombre "Maria" y apellido "Lopez"
    And ingresa su email "maria.lopez@example.com"
    And selecciona el genero Femenino
    And ingresa su numero movil "9876543210"
    And selecciona el hobby Sports
    And ingresa su direccion actual "Av. Larco 123, Trujillo"
    And hace clic en el boton Submit
    Then deberia ver el modal de confirmacion con el contenido "Maria Lopez"