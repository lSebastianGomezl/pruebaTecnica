# language: es
@travel @e2e
Característica: Reservar un destino turístico en línea
  Como Product Owner
  Quiero reservar un destino turístico en línea con filtros de precio
  Para que mis clientes tengan independencia al elegir su destino

  Antecedentes:
    Dado que el sitio web de reservas de viajes está abierto


  @critical @smoke
  Escenario: Reserva exitosa con código promocional y filtro de precio
    Dado que el usuario ingresa la fecha de salida "2026-09-01" y la fecha de regreso "2026-09-15"
    Y establece "2" adultos y "1" niños
    Cuando hace clic en el botón SELECCIONAR DESTINO
    Y hace clic en CARGAR MÁS para mostrar todos los destinos
    Y filtra los destinos por un precio máximo de "500"
    Y selecciona el destino "Flagstaff"
    Y completa la información personal:
      | nombre                | John Doe            |
      | correoElectronico     | johndoe@example.com |
      | numeroSeguroSocial    | 123-45-6789         |
      | numeroTelefono        | +17871234567        |
    Y carga el archivo "test_document.pdf"
    Y aplica el código promocional "PROMO10"
    Y acepta los términos y condiciones
    Cuando hace clic en PAGAR AHORA
    Entonces el sistema debe mostrar el mensaje "Destination Booked"


  @regression @outline
  Esquema del escenario: Reservar múltiples destinos con diferentes configuraciones
    Dado que el usuario ingresa la fecha de salida "<departureDate>" y la fecha de regreso "<returnDate>"
    Y establece "<adults>" adultos y "<children>" niños
    Cuando hace clic en el botón SELECCIONAR DESTINO
    Y hace clic en CARGAR MÁS para mostrar todos los destinos
    Y filtra los destinos por un precio máximo de "<maxPrice>"
    Y selecciona el destino "<destination>"
    Y completa la información personal:
      | nombre                | <name>        |
      | correoElectronico     | <email>       |
      | numeroSeguroSocial    | <ssn>         |
      | numeroTelefono        | <phoneNumber> |
    Y carga el archivo "test_document.pdf"
    Y aplica el código promocional "<promoCode>"
    Y acepta los términos y condiciones
    Cuando hace clic en PAGAR AHORA
    Entonces el sistema debe mostrar el mensaje "Destination Booked"

    Ejemplos:
      | departureDate | returnDate | adults | children | maxPrice   | destination | name        | email                  | ssn         | phoneNumber  | promoCode |
      | 2026-09-01    | 2026-09-15 | 2      | 1        | 500        | Tongli      | John Doe    | johndoe@example.com    | 123-45-6789 | +17871234567 | PROMO10   |
      | 2026-10-05    | 2026-10-20 | 1      | 3        | 800        | Flagstaff   | Jane Smith  | janesmith@example.com  | 987-65-4321 | +17877654321 | SUMMER20  |
      | 2026-11-10    | 2026-11-25 | 3      | 2        | 1000       | Shaheying   | Bob Johnson | bobjohnson@example.com | 456-78-9012 | +17879012345 | TRAVEL15  |