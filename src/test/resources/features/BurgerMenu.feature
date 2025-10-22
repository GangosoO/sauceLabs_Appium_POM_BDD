Feature: Burger Menu

  Background: Precondicion del Feature
    Given El usuario abre el Burger menu

  @regression @smoke
  Scenario:  Logout
    When El usuario hace click en logout
    Then Se debe redirigir a la pagina de Login

  @regression @smoke
  Scenario:  Cerrar burger Menu
    When El usuario hace click en X
    Then Verificamos la Pagina de Shopping