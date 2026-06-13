# language: es
@travel @non-critical
Característica: Reserva de viajes – casos límite y escenarios negativos
  Estos escenarios representan rutas no críticas identificadas durante la planificación de pruebas.
  Están documentados en Gherkin, pero no se automatizan en esta iteración.

  # TC-002: Reserva sin cargar un archivo
  @manual @negative
  Escenario: Intentar realizar una reserva sin cargar un archivo obligatorio
    Dado que el sitio web de reservas de viajes está abierto
    Y el usuario ingresa la fecha de salida "2024-09-01" y la fecha de regreso "2024-09-15"
    Y establece "2" adultos y "0" niños
    Cuando el usuario hace clic en el botón SELECCIONAR DESTINO
    Y hace clic en CARGAR MÁS para mostrar todos los destinos
    Y selecciona el destino "Maldivas"
    Y completa la información personal:
      | nombre              | John Doe            |
      | correoElectronico   | johndoe@example.com |
      | numeroSeguroSocial  | 123-45-6789         |
      | numeroTelefono      | +17871234567        |
    Y no carga ningún archivo
    Y acepta los términos y condiciones
    Cuando hace clic en PAGAR AHORA
    Entonces el sistema debe mostrar un error de validación por carga de archivo

  # TC-003: Código promocional inválido
  @manual @negative
  Escenario: Aplicar un código promocional inválido
    Dado que el sitio web de reservas de viajes está abierto
    Y el usuario ingresa la fecha de salida "2024-09-01" y la fecha de regreso "2024-09-15"
    Y establece "1" adultos y "0" niños
    Cuando hace clic en el botón SELECCIONAR DESTINO
    Y selecciona el destino "París"
    Y completa la información personal:
      | nombre              | Jane Smith            |
      | correoElectronico   | janesmith@example.com |
      | numeroSeguroSocial  | 987-65-4321           |
      | numeroTelefono      | +17877654321          |
    Y aplica el código promocional "INVALID999"
    Entonces el sistema debe mostrar un mensaje de código promocional inválido

  # TC-004: Reserva sin aceptar términos y condiciones
  @manual @negative
  Escenario: Intentar pagar sin aceptar los términos y condiciones
    Dado que el sitio web de reservas de viajes está abierto
    Y el usuario ingresa la fecha de salida "2024-09-01" y la fecha de regreso "2024-09-15"
    Y establece "2" adultos y "1" niños
    Cuando hace clic en el botón SELECCIONAR DESTINO
    Y selecciona el destino "Tokio"
    Y completa la información personal:
      | nombre              | Bob Johnson            |
      | correoElectronico   | bobjohnson@example.com |
      | numeroSeguroSocial  | 456-78-9012            |
      | numeroTelefono      | +17879012345           |
    Y carga el archivo "test_document.pdf"
    Y no acepta los términos y condiciones
    Cuando hace clic en PAGAR AHORA
    Entonces el sistema debe mostrar un error de validación por aceptación de términos y condiciones

  # TC-005: Validación del formato del número telefónico
  @manual @negative
  Escenario: Realizar una reserva con un formato incorrecto de número telefónico
    Dado que el sitio web de reservas de viajes está abierto
    Y el usuario ingresa la fecha de salida "2024-09-01" y la fecha de regreso "2024-09-15"
    Y establece "1" adultos y "0" niños
    Cuando hace clic en el botón SELECCIONAR DESTINO
    Y selecciona el destino "Maldivas"
    Y completa la información personal:
      | nombre              | Usuario de Prueba |
      | correoElectronico   | test@example.com  |
      | numeroSeguroSocial  | 111-22-3333       |
      | numeroTelefono      | 123456789         |
    Entonces el sistema debe mostrar un error de validación en el formato del número telefónico

  # TC-006: El filtro de precio muestra los destinos correctos
  @manual @validation
  Escenario: Verificar que el filtro de precio solo muestre destinos dentro del rango establecido
    Dado que el sitio web de reservas de viajes está abierto
    Y el usuario ingresa la fecha de salida "2024-09-01" y la fecha de regreso "2024-09-15"
    Y establece "2" adultos y "0" niños
    Cuando hace clic en el botón SELECCIONAR DESTINO
    Y hace clic en CARGAR MÁS para mostrar todos los destinos
    Y filtra los destinos por un precio máximo de "300"
    Entonces todos los destinos mostrados deben tener precios iguales o inferiores a "300"

  # TC-007: Verificar que CARGAR MÁS muestre destinos adicionales
  @manual @validation
  Escenario: Cargar más destinos incrementa la cantidad de resultados mostrados
    Dado que el sitio web de reservas de viajes está abierto
    Y el usuario ingresa la fecha de salida "2024-09-01" y la fecha de regreso "2024-09-15"
    Y establece "1" adultos y "0" niños
    Cuando hace clic en el botón SELECCIONAR DESTINO
    Entonces se muestra la lista inicial de destinos
    Cuando hace clic en CARGAR MÁS para mostrar todos los destinos
    Entonces la lista de destinos debe contener más elementos que antes

  # TC-008: Reserva únicamente con adultos, sin niños
  @manual @boundary
  Escenario: Realizar una reserva únicamente con adultos, sin niños
    Dado que el sitio web de reservas de viajes está abierto
    Y el usuario ingresa la fecha de salida "2024-10-01" y la fecha de regreso "2024-10-10"
    Y establece "4" adultos y "0" niños
    Cuando hace clic en el botón SELECCIONAR DESTINO
    Y hace clic en CARGAR MÁS para mostrar todos los destinos
    Y selecciona el destino "París"
    Y completa la información personal:
      | nombre              | Líder del Grupo    |
      | correoElectronico   | group@example.com  |
      | numeroSeguroSocial  | 777-88-9999        |
      | numeroTelefono      | +17875551234       |
    Y carga el archivo "test_document.pdf"
    Y acepta los términos y condiciones
    Cuando hace clic en PAGAR AHORA
    Entonces el sistema debe mostrar el mensaje "Destino Reservado"