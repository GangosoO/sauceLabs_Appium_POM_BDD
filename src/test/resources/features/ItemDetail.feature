Feature: Item Detail

  Background: Precondicion del Feature
    Given El usuario navega al detalle del Item con index 0

  @regression @smoke
  Scenario: Verificar la UI de la pagina de Item Detail
    Then El usuario verifica que la UI de la pagina de Item Detail sea Correcta

  @regression @smoke
  Scenario: Boton Back to Products
    When El usuario hace click en el boton Back to Products
    Then Se debe redirigir a la pagina de Shopping

  @regression @smoke
  Scenario: Regresar con Back
    When El usaurio presiona el boton back de su celular
    Then Se debe redirigir a la pagina de Shopping