# 🧪 Prueba Técnica QA Tester (UI + API + Documentación ISTQB)

**Candidata:** Andrea Chaparro (ISTQB Certified Tester Foundation Level 4.0)  
**Sistemas bajo prueba:**

* **Interfaz Web (UI):** [SauceDemo](https://saucedemo.com)
* **Servicios API REST:** [Restful Booker](https://restful-booker.herokuapp.com/apidoc)

---

## 1. Descripción del Proyecto

Este repositorio contiene la solución integral para la prueba técnica de Aseguramiento de Calidad (QA), diseñada bajo
estándares **ISTQB CTFL v4.0** y enfocada en la calidad del código, mantenibilidad y buenas prácticas:

* **Automatización Web (UI):** Framework desarrollado bajo el patrón **Page Object Model (POM)** y **BDD (Cucumber)**
  que valida el flujo crítico de compra en SauceDemo (autenticación, selección dinámica de productos por precio, cálculo
  financiero con precisión decimal, gestión dinámica del carrito y validación de campos obligatorios en checkout).
* **Automatización de Servicios (API):** Colección automatizada en Postman que cubre el ciclo de vida CRUD completo
  sobre Restful Booker (`POST /auth` → `POST /booking` → `GET` → `PUT` → `GET` → `DELETE` → `GET 404`), con
  encadenamiento dinámico de variables y aserciones funcionales y de tiempo de respuesta.
* **Documentación Formal QA:**  Plan y estrategia de pruebas, análisis y diseño de casos mediante una matriz ISTQB,
  reporte de defectos (`BUG-01` a `BUG-04`) y análisis de conclusiones.

### Estructura del Repositorio

```text
qa-technical-test/
├── ui/                                                     # Proyecto Maven de automatización Web (SauceDemo)
│   ├── src/test/java/com/ceiba/qa/
│   │   ├── pages/                                          # LoginPage, InventoryPage, CartPage, CheckoutPage
│   │   ├── runners/                                        # TestRunner (Ejecutor centralizado Cucumber + JUnit 5)
│   │   ├── steps/                                          # LoginSteps, CompraSteps y Hooks (@After, @AfterStep)
│   │   └── utils/                                          # DriverManager, ConfigReader y Logs (Log4j2)
│   ├── src/test/resources/
│   │   ├── features/
│   │   │   ├── 01_Login.feature                            # Escenario de autenticación estándar
│   │   │   ├── 02_CompraSauceDemo.feature                  # Flujo 1: Selección dinámica min/max + cálculo total + compra exitosa
│   │   │   └── 03_CarritoValidaciones.feature              # Flujo 2: Eliminación dinámica + validación checkout
│   │   ├── config.properties                               # URL base y credenciales externalizadas
│   │   └── log4j2.xml                                      # Configuración de logs de ejecución
│   └── pom.xml                                             # Dependencias Maven
│
├── api/                                                    # Suite de pruebas automatizadas REST (Restful Booker)
│   ├── Restful-Booker-QA.postman_collection.json           # Colección Postman con ciclo CRUD y aserciones JS
│   └── Enviroment Restful.postman_environment.json         # Variables de entorno (base_url, token, bookingid)
│
├── documentation/                                          # Documentación formal QA (Estándar ISTQB CTFL v4.0)
│   ├── 01_Plan_de_Pruebas.md                               # Alcance, riesgos, estrategia y criterios de prueba
│   ├── 02_Casos_de_Prueba.md                               # Matriz de diseño ISTQB y trazabilidad BDD/API
│   ├── 03_Reporte_de_Bugs.md                               # Registro formal de defectos hallados (BUG-01 a BUG-04)
│   └── 04_Feedback_y_Conclusiones.md                       # Análisis técnico y respuestas de cierre
│
├── reports/                                                # Evidencias de ejecución y defectos
│   ├── ui-report/
│   │   ├── bugs/
│   │   │   └── evidencia_bug02_punto_flotante.png          # Evidencia visual defecto punto flotante UI
│   │   ├── ui-cucumber-report.html                         # Reporte HTML Cucumber con capturas paso a paso
│   │   ├── ui-execution.log                                # Log detallado de ejecución UI (Log4j2)
│   │   ├── ejecucion-ui-login.png                          # Evidencia ejecución escenario Login
│   │   ├── ejecucion-ui-flujo 1-compra-sauce-demo.png      # Evidencia ejecución Flujo 1
│   │   └── ejecucion-ui-flujo 2-carrito-validaciones-checkout.png # Evidencia ejecución Flujo 2
│   └── api-report/
│       ├── bugs/
│       │   ├── evidencia_bug01_auth_200ok.png              # Evidencia visual BUG-01 (POST /auth 200 OK)
│       │   ├── evidencia_bug03_eliminar_reserva.png        # Evidencia visual BUG-03 (DELETE 201 Created)
│       │   └── evidencia_bug04_fechas_invalidas.png        # Evidencia visual BUG-04 (checkout < checkin)
│       ├── ejecucion-api-postman-collection-runner.png     # Evidencia resultados 100 % exitosos API
│       └── ejecucion-api-postman-collection-runner-view-results.png # Evidencia resultados 100 % exitosos API
│
└── README.md                                               # Guía técnica del proyecto
```

---

## 2. Herramientas Utilizadas

| Capa / Propósito         | Herramientas y Tecnologías                                                                                                             |
|:-------------------------|:---------------------------------------------------------------------------------------------------------------------------------------|
| **Automatización UI**    | Java 17+ (probado en java 21.0.5), Selenium WebDriver 4.27.0, Cucumber 7.20.1 (Gherkin / BDD), JUnit 5 (5.11.4), Apache Maven (3.9.12) |
| **Logs y Evidencias UI** | Apache Log4j2 2.26.0 (`ui-execution.log`) y Cucumber HTML Reporter (`@AfterStep` screenshots)                                          |
| **Automatización API**   | Postman Desktop (probado en version postman 11.87.2) (Collection Runner, Post-Response/Tests en JavaScript y Environments)             |
| **Control de Versiones** | Git y GitHub                                                                                                                           |
| **Metodología QA**       | ISTQB Foundation Level 4.0 (CTFL v4.0)                                                                                                 |

---

## 3. Requisitos

* **Java JDK:** Versión 17 o superior configurada en la variable de entorno `JAVA_HOME`.
* **Apache Maven:** Versión 3.8 o superior configurada en el `PATH` del sistema.
* **Navegador Web:** Google Chrome actualizado (Selenium 4 gestiona automáticamente el
  controlador del navegador sin descargas manuales).
* **Postman:** Postman Desktop (v10 o superior) para importar y ejecutar la colección API.
* **Conexión a Internet:** Requerida para resolver dependencias Maven en la primera compilación y acceder a SauceDemo y
  Restful Booker.

---

## 4. Instalación

1. Clonar el repositorio desde GitHub:
   ```bash
   git clone https://github.com/andrea19chaparro/qa-technical-test.git
   cd qa-technical-test
   ```
2. Descargar las dependencias y compilar el proyecto UI con Maven:
   ```bash
   cd ui
   mvn clean compile
   ```
3. Para el módulo API, abrir **Postman Desktop**, hacer clic en **Import** y cargar los dos archivos ubicados en la
   carpeta `api/`:
    * `api/Restful-Booker-QA.postman_collection.json`
    * `api/Enviroment Restful.postman_environment.json`

---

## 5. Configuración

* **Configuración UI (`ui/src/test/resources/config.properties`):**  
  Centraliza la URL base y credenciales de prueba fuera del código fuente para facilitar su mantenimiento:
  ```properties
  base.url=https://saucedemo.com
  user.standard=standard_user
  password.default=secret_sauce
  ```
* **Configuración de Logs (`ui/src/test/resources/log4j2.xml`):**  
  Configura la salida de trazas de ejecución tanto en consola como en el archivo `reports/ui-report/ui-execution.log`.
* **Configuración API (`api/Enviroment Restful.postman_environment.json`):**  
  Define la variable `base_url` (`https://restful-booker.herokuapp.com`) y las variables dinámicas `token` y `bookingid`
  que se
  alimentan automáticamente durante la corrida. Antes de ejecutar, seleccionar el entorno **`Enviroment Restful`** en la
  esquina superior derecha de Postman.

---

## 6. Ejecución (UI, API)

### 6.1 Ejecución UI (SauceDemo)

Desde la carpeta `ui/`, ejecutar la suite completa de Cucumber con Maven:

 ```bash
     cd ui
     mvn test
 ```

* **Escenarios ejecutados:**
    * `01_Login.feature`: Autenticación exitosa con `standard_user`.
    * `02_CompraSauceDemo.feature`: Ordenamiento por precio, selección dinámica del producto más económico y el más
      costoso, validación matemática `Subtotal + Impuesto = Total` y confirmación de orden.
    * `03_CarritoValidaciones.feature`: Agregado de 3 productos, eliminación dinámica del de mayor precio, validación de
      error ante campos obligatorios vacíos en checkout.

### 6.2 Ejecución API (Restful Booker)

1. En **Postman Desktop**, verificar que esté activo el entorno **`Enviroment Restful`**.
2. Hacer clic en los tres puntos (`...`) junto a la colección **`Restful-Booker-QA`** → **Run collection** → **Run**.
3. Se ejecutará en cadena el flujo completo: `POST /auth` → `POST /booking` → `GET /booking/{{bookingid}}` →
   `PUT /booking/{{bookingid}}` → `GET /booking/{{bookingid}}` → `DELETE /booking/{{bookingid}}` →
   `GET /booking/{{bookingid}}` (validando `404 Not Found`).

### 6.3 Performance y Pipeline (Fuera de Alcance)

* **Performance:** De acuerdo con lo definido en la Sección 1 (*Alcance de las Pruebas*) del Plan de Pruebas (
  `01_Plan_de_Pruebas.md`), las pruebas de carga y estrés están **fuera del alcance** de esta entrega; únicamente se
  incluyeron validaciones básicas de tiempo de respuesta (`< 2000 ms`) en los endpoints de la API.
* **Pipeline (CI/CD):** La configuración de flujos de integración continua queda **fuera del alcance** de la presente
  prueba técnica, realizándose la ejecución de manera local mediante Apache Maven (`mvn test`) y Postman Runner.

---

## 7. Generación de Reportes

* **Reporte UI (Cucumber HTML + Capturas + Logs):**
    * Al finalizar `mvn test`, Cucumber genera automáticamente el reporte visual autocontenido en
      `reports/ui-report/ui-cucumber-report.html` con capturas de pantalla incrustadas en cada paso (`@AfterStep`),
      junto con el registro detallado de eventos en **`reports/ui-report/ui-execution.log`**.
    * *Nota:* Para visualizar el reporte HTML renderizado con sus capturas, abrir el archivo localmente en un navegador
      web tras clonar el repositorio.
* **Reportes y Evidencias API:**
    * Las capturas de la ejecución completa del Collection Runner se encuentran en
      *`reports/api-report/ejecucion-api-postman-collection-runner.png`* y
      *`reports/api-report/ejecucion-api-postman-collection-runner-view-results.png`*.
* **Evidencias de Defectos:**
    * Almacenadas por capa en **`reports/ui-report/bugs/`** y **`reports/api-report/bugs/`**.

---

## 8. Resultados

### Resumen de Ejecución Automatizada

| Suite                    |                      Escenarios / Peticiones Ejecutadas                       |   Aserciones Validadas    |    Estado Final    |
|:-------------------------|:-----------------------------------------------------------------------------:|:-------------------------:|:------------------:|
| **UI (SauceDemo)**       | 3 escenarios BDD (`01_Login`, `02_CompraSauceDemo`, `03_CarritoValidaciones`) |      100 % exitosas       |  ✅ **PASS (3/3)**  |
| **API (Restful Booker)** |     7 peticiones encadenadas (ciclo CRUD + `Teardown` + validación `404`)     | 25/25 aserciones exitosas | ✅ **PASS (100 %)** |

### Resumen de Hallazgos y Documentación ISTQB (`documentation/`)

1. [`01_Plan_de_Pruebas.md`](./documentation/01_Plan_de_Pruebas.md) — Planeación y Estrategia de pruebas, riesgos
   cuantitativos y
   criterios de entrada/salida.
2. [`02_Casos_de_Prueba.md`](./documentation/02_Casos_de_Prueba.md) — Matriz de 14 casos de prueba diseñados bajo
   técnicas ISTQB
   CTFL v4.0 y trazabilidad.
3. [`03_Reporte_de_Bugs.md`](./documentation/03_Reporte_de_Bugs.md) — Documentación formal de **4 defectos reales
   hallados**:
    * **BUG-01 (API — Severidad Media):** `POST /auth` retorna `200 OK` ante credenciales inválidas, vacías o nulas.
    * **BUG-02 (UI — Severidad Media):** Error de precisión flotante en `Item total: $57.980000000000004` en SauceDemo.
    * **BUG-03 (API — Severidad Baja):** `DELETE /booking/{id}` responde `201 Created` en lugar de `200 OK` /
      `204 No Content`.
    * **BUG-04 (API — Severidad Alta):** `POST /booking` permite crear reservas con fecha `checkout` anterior al
      `checkin`.
4. [`04_Feedback_y_Conclusiones.md`](./documentation/04_Feedback_y_Conclusiones.md) — Análisis técnico de riesgos,
   regresión y oportunidades de mejora.

---

## 9. Decisiones Técnicas Relevantes

* **Selección y eliminación dinámica por precio en UI:** En lugar de usar localizadores fijos por nombre de producto,
  las clases `InventoryPage` y `CartPage` recorren dinámicamente los elementos visibles, convierten sus precios a
  valores numéricos y seleccionan o eliminan los extremos (`mínimo` y `máximo`), garantizando que las pruebas sigan
  funcionando aunque cambie el catálogo.
* **Precisión financiera con `BigDecimal`:** Al detectar el defecto de punto flotante en SauceDemo (
  `$57.980000000000004` — `BUG-02`), se utilizó `java.math.BigDecimal` con redondeo estándar (`RoundingMode.HALF_UP`) a
  dos decimales para validar exactamente la regla `Subtotal + Impuesto = Total`.
* **Sincronización con Esperas Explícitas (`WebDriverWait`):** Se evitó el uso de pausas rígidas (`Thread.sleep`),
  utilizando esperas explícitas condicionadas al estado real de los elementos en el DOM para reducir falsos positivos y
  mejorar la velocidad de ejecución.
* **Estrategia de Localizadores Robustos (`POM`):** Se estableció como prioridad utilizar atributos únicos (`By.id`)
  como primera opción, seguidos de `By.className` y `By.cssSelector`, evitando completamente el uso de `XPath` frágiles
  ante posibles cambios en la estructura HTML de la interfaz.
* **Aislamiento y limpieza automática en API (*Teardown*):** Cada ejecución en Postman crea su propia reserva (
  `POST /booking`), captura el `bookingid` dinámicamente, la actualiza (`PUT`), la elimina (`DELETE`) y confirma que ya
  no exista (`GET` → `404 Not Found`), evitando dependencia de datos previos y manteniendo limpio el ambiente
  compartido.

