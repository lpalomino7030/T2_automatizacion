Feature: Validar el título de la página de Google

  Scenario: Verificar que el título de Google contiene el texto esperado
    Given que abro la página
    When obtengo el título de la página
    Then el título debe contener el texto "Google"
    And muestro el resultado en consola
    And cierro el navegador