Feature: Realizar fliujo de Compra en la aplicación

    
    @ComprarProducto
    Scenario: Login exitoso
      Given que abre la aplicación
      When ingresa credenciales válidas
      And selecciona dos producto
      And completa el formulario de compra
      Then debería ver el mensaje de confirmación "THANK YOU FOR YOUR ORDER"
      
