# Travel Automation E2E – Serenity BDD + ScreenPlay Pattern

Proyecto de automatización E2E para **https://demo.testim.io/** usando:

- **Java 17**
- **Gradle** (gestor de dependencias)
- **Serenity BDD** + **ScreenPlay Pattern**
- **Cucumber 7** + **Gherkin** (BDD)
- **Selenium 4** + **WebDriverManager**
- **JUnit 5** con ejecución paralela

---

## Arquitectura ScreenPlay

```
Actor
 ├── Abilities     
 ├── Tasks         
 ├── Interactions  
 └── Questions
```

---

## Requisitos Previos

| Herramienta | Versión mínima |
|-------------|---------------|
| JDK         | 17            |
| Gradle      | 8.x (wrapper incluido) |
| Chrome      | Última estable |
| IntelliJ IDEA | 2023.x+ |



## Ejecución

### Todos los tests (excluye @manual)
```bash
./gradlew clean test aggregate
```

### Solo smoke tests
```bash
./gradlew clean test -Dcucumber.filter.tags="@smoke" aggregate
```

### Solo regression
```bash
./gradlew clean test -Dcucumber.filter.tags="@regression" aggregate
```

### Modo headless (para CI/CD)
```bash
./gradlew clean test -Dheadless=true aggregate
```

### Ejecución paralela (configurada por defecto)
La paralelización está habilitada en `junit-platform.properties`:
```properties
cucumber.execution.parallel.enabled=true
cucumber.execution.parallel.config.fixed.parallelism=2
```

---

## Parametrización

Los datos de prueba se pueden pasar de 3 formas:

### 1. Desde el Feature (Scenario Outline)
```gherkin
Examples:
  | departureDate | destination | maxPrice | promoCode |
  | 2024-09-01    | Maldives    | 500      | PROMO10   |
```

### 2. Desde YAML (`src/test/resources/testdata/booking_data.yml`)
```yaml
scenarios:
  - id: TC-001
    destination: "Maldives"
    promoCode: "PROMO10"
```

### 3. Desde propiedades del sistema
```bash
./gradlew test -Ddestination="Paris" -DpromoCode="SUMMER20"
```

---

## Reporte Serenity

Después de ejecutar, abrir:
```
target/site/serenity/index.html
```

---

## Plan de Pruebas

| ID     | Escenario                              | Tipo         | Estado      |
|--------|----------------------------------------|--------------|-------------|
| TC-001 | Booking completo happy path            | Crítico      | Automatizado |
| TC-002 | Scenario Outline múltiples destinos    | Crítico      | Automatizado |
| TC-003 | Booking sin archivo adjunto            | No crítico   | Manual       |
| TC-004 | Código promocional inválido            | No crítico   | Manual       |
| TC-005 | Pagar sin aceptar términos             | No crítico   | Manual       |
| TC-006 | Número de teléfono en formato inválido | No crítico   | Manual       |
| TC-007 | Verificar filtro de precio             | No crítico   | Manual       |
| TC-008 | LOAD MORE muestra más destinos         | No crítico   | Manual       |
| TC-009 | Booking sólo adultos sin niños         | No crítico   | Manual       |

---

## Reporte de Bugs

### BUG-001
- **Título:** Input de teléfono no valida el prefijo +1787 en el lado cliente
- **Severidad:** Alta
- **Pasos para reproducir:**
  1. Llenar el formulario con número sin prefijo +1787
  2. Presionar PAY NOW
- **Resultado esperado:** Error de validación visible
- **Resultado actual:** El formulario se envía sin validación del prefijo

### BUG-002
- **Título:** El botón PAY NOW no está deshabilitado sin adjuntar archivo
- **Severidad:** Media  
- **Pasos para reproducir:**
  1. Llenar todos los campos excepto el archivo
  2. Presionar PAY NOW
- **Resultado esperado:** Botón deshabilitado o mensaje de error
- **Resultado actual:** Formulario intenta enviarse sin archivo

---
