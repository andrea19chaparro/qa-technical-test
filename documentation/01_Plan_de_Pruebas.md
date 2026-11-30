# 📋 Planeación y Estrategia de Pruebas (Estándar ISTQB)

**Autora:** Andrea Chaparro (ISTQB Certified Tester Foundation Level 4.0)  
**Bases de Prueba :** Especificación funcional de la prueba técnica QA (Ceiba Software), flujos de usuario en        
**SauceDemo** (`https://www.saucedemo.com`) y documentación oficial de endpoints de **Restful Booker** (
`https://restful-booker.herokuapp.com/apidoc/`).

---

## 1. Objetivo de las Pruebas

Aplicar un enfoque preventivo (*Shift-Left Testing*) desde el análisis temprano de requerimientos y documentación de
endpoints antes de codificar las pruebas, con el fin de verificar la calidad funcional, la exactitud en cálculos
financieros de compra y la integridad de datos en los flujos críticos de negocio de **SauceDemo** y los servicios REST
de **Restful Booker**, previniendo defectos de alto impacto mediante pruebas automatizadas repetibles, independientes y
trazables.

---

## 2. Alcance

* **Dentro del alcance:**
    * **Nivel de Prueba de Sistema E2E (UI Web - SauceDemo):** Autenticación de usuario estándar, ordenamiento dinámico
      del catálogo por precio, selección dinámica de extremos de menor y mayor precio, validación aritmética de
      totales (
      `Subtotal + Impuesto = Total`), gestión dinámica de carrito (eliminación del ítem más costoso) y validación de
      campos obligatorios en checkout.
    * **Nivel de Prueba de Integración de Sistemas (API REST - Restful Booker):** Autenticación (`POST /auth`), ciclo
      CRUD completo (`POST`, `GET`, `PUT`, `DELETE`) con encadenamiento dinámico de `token` y `bookingid`, validación de
      contrato/esquema JSON, tiempos de respuesta menor a 2 segundos, manejo de errores y limpieza de datos (
      *Teardown*).
    * **Proceso de Pruebas (Enfoque ISTQB):**
        * **Planificación:** Definición de alcance, recursos, tiempos y riesgos antes de iniciar.
        * **Monitorización y Control:** Seguimiento continuo comparando el progreso real frente a lo planeado para
          controlar
          el cumplimiento de las actividades.
        * **Análisis (*¿Qué probar?*):** Identificación de las condiciones de prueba y listado inicial de escenarios a
          partir de las bases de prueba.
        * **Diseño (*¿Cómo probar?*):** Selección de técnicas, tipos y niveles de prueba para transformar las
          condiciones en
          casos de prueba estructurados.
        * **Implementación (*¿Tenemos todo lo necesario para ejecutar?*):** Preparación de datos y accesos de prueba,
          construcción de scripts automatizados y configuración de logs (`log4j2.xml`).
        * **Ejecución:** Corrida de las suites automatizadas (UI y API), verificación de resultados reales frente a
          esperados y registro formal de los defectos hallados.
        * **Compleción:** Cierre de actividades de prueba, consolidación de reportes/evidencias y redacción de lecciones
          aprendidas y conclusiones.

* **Fuera del alcance:**
    * Pruebas de rendimiento/carga y configuración de pipeline CI/CD. Aplicando el principio ISTQB de priorización
      basada en riesgo y contexto, se concentrará el esfuerzo en garantizar la máxima calidad, estabilidad y
      mantenibilidad de la arquitectura UI, API y Documentación.

---

## 3. Tipos de Prueba Considerados (Clasificación ISTQB)

* **Pruebas Funcionales (diseñadas con técnicas de Caja Negra):** Validación del comportamiento observable del sistema
  frente a los flujos de negocio esperados (compra completa, gestión de carrito y operaciones CRUD).
* **Pruebas No Funcionales (Eficiencia de Desempeño a nivel de petición):** Verificación de umbrales de tiempo de
  respuesta en servicios REST (`responseTime < 2000 ms`), asegurando que cada petición responda en menos de 2 segundos.
* **Pruebas basadas en la experiencia (Predicción de errores y pruebas exploratorias):** Evaluación del comportamiento
  del sistema ante escenarios negativos como entradas inválidas, vacías, nulas o consultas a recursos inexistentes (
  `404 Not Found`).
* **Pruebas de Humo (*Smoke Testing*):** Enfoque de ejecución rápida dentro de las pruebas funcionales (verificación
  inicial *smoke/sanity*, más que un tipo de prueba independiente según CTFL v4.0), utilizado para validar los flujos
  principales y de mayor riesgo del negocio y confirmar la estabilidad básica del sistema antes de pruebas más
  profundas.
* **Pruebas de Regresión Automatizadas:** Suite estructurada para garantizar que los flujos críticos puedan reejecutarse
  de manera limpia e independiente sin degradación funcional.
* **Pruebas de Confirmación (*Re-testing*):** Pruebas planificadas para ejecutarse en caso de que se corrija algún bug
  que se encuentre y se libere una nueva versión, verificando el paso a paso del reporte para
  confirmar su solución.

---

## 4. Matriz de Riesgos Identificados (Riesgos de Producto)

Siguiendo el enfoque **ISTQB de Pruebas Basadas en el Riesgo**, se evalúa cada riesgo al ejecutar la fórmula (Riesgo=
Probabilidad*impacto), para calcular cuantitativamente el riesgo y definir acciones de mitigación:

| ID       | Riesgo de Producto Identificado                                                                              | Probabilidad |   Impacto   | Nivel de Riesgo | Acción de Mitigación                                                                                                     |
|:---------|:-------------------------------------------------------------------------------------------------------------|:------------:|:-----------:|:---------------:|:-------------------------------------------------------------------------------------------------------------------------|
| **R-01** | Cálculo incorrecto de impuestos o valor total en el resumen de compra (SauceDemo).                           |   Media(2)   | **Alto(3)** |   **Alto(6)**   | Implementar aserción matemática exacta en código: `Subtotal + Impuesto = Total`.                                         |
| **R-02** | Fallo de scripts UI por cambios en el catálogo o precios (dependencia de datos fijos).                       | **Alta(3)**  | **Alto(3)** | **Crítico(9)**  | Programar lógica dinámica que recorre los precios visibles para seleccionar/eliminar menor y mayor valor.                |
| **R-03** | Fallos intermitentes en las pruebas automatizadas cuando un elemento web tarda en aparecer.                  |   Media(2)   |  Media(2)   | **Moderado(4)** | Implementar esperas explícitas (`WebDriverWait`).                                                                        |
| **R-04** | Fallos en las pruebas API por usar IDs de reserva fijos y dejar datos de prueba sin eliminar en el servidor. | **Alta(3)**  | **Alto(3)** | **Crítico(9)**  | Uso de `bookingid` dinámico y ejecución obligatoria de `DELETE` + verificación `404`.                                    |
| **R-05** | Manejo inconsistente de códigos de estado HTTP o respuestas ambiguas ante fallos de autenticación en API.    | **Alta(3)**  |  Media(2)   |   **Alto(6)**   | Incorporar pruebas basadas en la experiencia para calcular escenarios borde, negativos, nulos o ausencia de algún campo. |

---

## 5. Priorización de Pruebas

Siguiendo el principio **ISTQB de Pruebas Basadas en el Riesgo**, el orden de ejecución se define directamente según el
**nivel de riesgo obtenido en la matriz** (de mayor a menor puntuación):

1. **Prioridad 1 — Riesgo Crítico (9) [Automatizada]:**
    * **UI (`R-02`):** Selección dinámica de productos por precio (menor y mayor valor) en el flujo de compra y gestión
      del carrito.
    * **API (`R-04`):** Ciclo CRUD completo (`POST`, `GET`, `PUT`, `DELETE`) con encadenamiento dinámico de `bookingid`
      y limpieza de datos.
2. **Prioridad 2 — Riesgo Alto (6) [Automatizada / Documentada]:**
    * **UI (`R-01`):** Validación matemática exacta en el checkout (`Subtotal + Impuesto = Total`) y bloqueo ante campos
      obligatorios vacíos.
    * **API (`R-05`):** Pruebas negativas y de borde sobre autenticación (`/auth`) con credenciales inválidas, vacías o
      nulas.
3. **Prioridad 3 — Riesgo Moderado (4) [Transversal]:**
    * **UI (`R-03`):** Validación de estabilidad y sincronización de elementos mediante esperas explícitas (
      `WebDriverWait`) en todos los escenarios.

---

## 6. Herramientas Seleccionadas y Justificación

* **Java + Selenium WebDriver + Cucumber (BDD) + Page Object Model (POM):**
    * *Justificación:* Permite aplicar Desarrollo Guiado por el Comportamiento (DGC / BDD) con formato
      `Given/When/Then` (práctica de prueba temprana / desplazamiento a la izquierda *Shift-Left*) mediante archivos
      `.feature` en Gherkin fáciles de leer tanto para negocio como para QA, mientras que POM **separa** los
      localizadores e interacciones web (`pages/`) de la lógica de las pruebas (`steps/`), facilitando la reutilización
      y el mantenimiento del código. Se complementa con `config.properties` (para guardar la URL y credenciales fuera
      del código), `log4j2.xml` (para el registro detallado de logs) y un método `@AfterStep` en `Hooks` que permitirá
      tomar automáticamente una captura de pantalla después de cada paso y la adjunta directamente al reporte HTML de
      Cucumber para tener evidencia visual completa de toda la ejecución.

* **Postman (Aserciones en JavaScript + Environment):**
    * *Justificación:* Facilita la validación rápida y encadenada de servicios REST mediante variables de entorno (
      `environment.json`), permitiendo verificar códigos de estado, estructura JSON, datos enviados vs. recibidos y
      tiempos de respuesta **de manera que cualquier persona pueda importar ambos archivos en otro equipo y ejecutarlos
      sin configuraciones adicionales**.

---

## 7. Estrategia de Automatización

La estrategia técnica de implementación se fundamentará en cinco pilares claros:

1. **Arquitectura Organizada por Capas:** Se estructurará una separación clara entre los escenarios escritos en lenguaje
   de negocio (
   `features/`), la lógica de los pasos (`steps/`), los elementos e interacciones de cada pantalla (`pages/`) y las
   clases de soporte centralizadas en `utils/`:
    * **`DriverManager`:** Administra la instancia del navegador (WebDriver).
    * **`ConfigReader`:** Lee la URL base y credenciales desde `config.properties` para evitar datos quemados en el
      código.
    * **`Logs`:** Clase utilitaria con métodos estáticos (`info`, `warn`, `error`) basada en Log4j2 (`"QA-AUTOMATION"`)
      para centralizar y estandarizar el registro de mensajes durante la ejecución.
2. **Ejecución Centralizada de Escenarios (`runners/`):** Uso de la clase ejecutora (`TestRunner`) con Cucumber y JUnit
   como punto de entrada único para enlazar los escenarios `.feature` con sus `steps/` y configurar automáticamente la
   salida del reporte HTML.
3. **Independencia y Limpieza de Pruebas:** Cada escenario UI cerrará limpiamente su navegador al finalizar mediante el
   hook `@After` en `Hooks.java` para no afectar la siguiente prueba, y cada ejecución API creará, consultará,
   actualizará y eliminará su propio `bookingid` (`DELETE`) sin dejar datos residuales.
4. **Esperas Explícitas (Sin Esperas Fijas):** Uso exclusivo de esperas explícitas (`WebDriverWait`) que esperan
   exactamente a que los elementos estén visibles o listos en pantalla, eliminando por completo el uso de
   `Thread.sleep()`.
5. **Trazabilidad y Evidencia Automática:** Se configurará la captura de pantalla automática al finalizar cada paso (
   `@AfterStep` en
   `Hooks.java`) incrustada directamente en el reporte HTML de Cucumber, acompañada del registro de eventos con
   `Logs.java`.

---

## 8. Criterios de Entrada y Salida

### Criterios de Entrada

* Disponibilidad y conectividad estable hacia `https://www.saucedemo.com` y
  `https://restful-booker.herokuapp.com/apidoc/`.
* Credenciales de prueba válidas disponibles (`standard_user`).
* Entorno de ejecución listo (Java JDK, Maven, Google Chrome y Postman) con dependencias compilando sin errores.

### Criterios de Salida

* 100 % de los escenarios automatizados priorizados deberán ejecutarse con estado exitoso (`BUILD SUCCESS` en UI y
  `0 Errors` en
  API).
* Reportes de ejecución deberán quedar generados y almacenados en `reports/` (reporte HTML con evidencias paso a paso y
  captura de
  ejecución de Postman).
* Todos los defectos que se identifiquen durante las pruebas deberán quedar documentados formalmente en el reporte de
  hallazgos.
