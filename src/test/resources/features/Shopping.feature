Feature: Shopping

  Background: Precondicion del Feature
    Given Navegar a la pagina del Shopping

  @regression @smoke
  Scenario:  Verificar la UI de la pagina de Shopping
    Then El usuario verifica que la UI de la pagina de Shopping es correcta

  @regression @smoke
  Scenario: Agregar al carrito arrastrando
    When Activar lista Vertical
    And El usuario agrega al carrito los items con indices:
      | 0 |
      | 2 |
      | 3 |
    Then El usuario Verifica que haya 3 items en el carrito
