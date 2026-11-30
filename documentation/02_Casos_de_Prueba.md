# 🧪 Diseño de Escenarios y Casos de Prueba (Estándar ISTQB)

**Autora:** Andrea Chaparro (ISTQB Certified Tester Foundation Level 4.0)  
**Bases de Prueba:** Especificación funcional de la prueba técnica QA (Ceiba Software), aplicación web **SauceDemo** (
`https://www.saucedemo.com`) y documentación oficial de endpoints de **Restful Booker** (
`https://restful-booker.herokuapp.com/apidoc/`).

---

## 1. Técnicas de Diseño Aplicadas (ISTQB CTFL v4.0)

Para maximizar la cobertura con el menor número de casos redundantes, se aplicaron técnicas formales de diseño de **Caja
Negra** y **Basadas en la Experiencia**:

* **Partición de Equivalencia (EP):** División de los datos de entrada en clases válidas e inválidas para probar un
  representante por cada grupo (credenciales válidas vs. bloqueadas/inválidas en login, y datos completos vs. campos
  obligatorios omitidos en checkout).
* **Análisis del Valor Frontera (BVA):** Evaluación en los extremos de cada grupo de partición de equivalencia y precios
  del catálogo (producto de menor valor y producto de mayor valor).
* **Prueba de Tabla de Decisión (DT):** Validación de combinaciones de condiciones y reglas de negocio (cálculo
  aritmético `Subtotal + Impuesto = Total` y validación de respuestas HTTP según encabezado y cuerpo JSON(Body)).
* **Prueba de Transición de Estado (STT):** Verificación del ciclo de vida de los recursos y cambios de estado
  permitidos (`Carrito vacío -> 1 ítem -> 2 ítems -> Orden confirmada` y `Agregar 3 ítems -> Eliminar 1 ítem (2 ítems)`
  en UI;
  `Reserva creada -> Consultada -> Actualizada -> Consultar Actualización -> Eliminada -> 404 Not Found después de eliminada`
  en API).
* **Predicción de Errores (*Error Guessing*):** Diseño de pruebas negativas basadas en la experiencia sobre puntos
  propensos a fallos en APIs REST, como el envío de valores nulos (`null`), cadenas vacías (`""`) o credenciales
  malformadas en `POST /auth` para verificar el manejo correcto de códigos de error HTTP.

---

## 2. Matriz de Casos de Prueba — Automatización UI (SauceDemo)

| ID Caso      | Módulo / Flujo               | Escenario y Condición de Prueba                                                                                          | Tipo de Prueba        | Técnica ISTQB                                      | Datos de Prueba                                                        | Resultado Esperado                                                                                                        | Prioridad / ¿Automatizado? |
|:-------------|:-----------------------------|:-------------------------------------------------------------------------------------------------------------------------|:----------------------|:---------------------------------------------------|:-----------------------------------------------------------------------|:--------------------------------------------------------------------------------------------------------------------------|:---------------------------|
| **TC-UI-01** | Autenticación (`Login`)      | Inicio de sesión exitoso con credenciales estándar válidas.                                                              | Positivo / Funcional  | Partición de Equivalencia (Clase válida)           | `user`: `standard_user`<br>`pass`: `secret_sauce`                      | Acceso permitido y redirección al inventario (`/inventory.html`).                                                         | **Crítico (9) — Sí**       |
| **TC-UI-02** | Autenticación (`Login`)      | Intento de inicio de sesión con usuario bloqueado por el sistema.                                                        | Negativo / Funcional  | Partición de Equivalencia (Clase inválida)         | `user`: `locked_out_user`<br>`pass`: `secret_sauce`                    | Acceso denegado y despliegue del mensaje `Epic sadface: Sorry, this user has been locked out.`                            | **Moderado (4) — No**      |
| **TC-UI-03** | Flujo 1: Selección Dinámica  | Ordenar el catálogo por precio (`Price low to high`) y agregar dinámicamente el producto más económico y el más costoso. | Positivo / De Negocio | Análisis del Valor Frontera (Extremos min/max)     | Filtro: `Price (low to high)`                                          | El carrito contiene exactamente 2 productos correspondientes al menor y mayor precio actual del catálogo.                 | **Crítico (9) — Sí**       |
| **TC-UI-04** | Flujo 1: Checkout y Fórmula  | Completar datos de envío y validar la regla financiera `Subtotal + Impuesto = Total`.                                    | Positivo / De Negocio | Prueba de Tabla de Decisión / Regla de Negocio     | `First Name`: Andrea<br>`Last Name`: Chaparro<br>`Postal Code`: 150001 | La suma exacta de `Subtotal + Tax` coincide con el `Total` mostrado y se confirma la orden (`Thank you for your order!`). | **Alto (6) — Sí**          |
| **TC-UI-05** | Flujo 2: Gestión de Carrito  | Agregar 3 productos diferentes al carrito, identificar dinámicamente el de mayor precio y eliminarlo.                    | Positivo / De Negocio | Análisis del Valor Frontera + Transición de Estado | 3 productos distintos del inventario                                   | El contador del carrito se actualiza de `3` a `2`, confirmando que se eliminó el producto más costoso.                    | **Crítico (9) — Sí**       |
| **TC-UI-06** | Flujo 2: Validación Checkout | Intentar continuar en el checkout dejando campos obligatorios vacíos.                                                    | Negativo / Funcional  | Partición de Equivalencia (Clase inválida / vacío) | `First Name`: `""` (vacío)                                             | El sistema bloquea el avance al resumen y muestra la alerta `Error: First Name is required`.                              | **Alto (6) — Sí**          |

### 2.1 Relación con los Escenarios BDD a Automatizar (Gherkin `.feature`)

Para mantener trazabilidad entre el análisis y diseño ISTQB con los productos de trabajo de implementación (
`ui/src/test/resources/features/`), cada caso UI priorizado se estructurará en:

| ID Caso ISTQB          | Archivo `.feature`                           | Escenario Gherkin Implementado                                                                                                             |
|:-----------------------|:---------------------------------------------|:-------------------------------------------------------------------------------------------------------------------------------------------|
| **TC-UI-01**           | `01_Login.feature`                           | Inicio de sesión exitoso con usuario estándar (`standard_user`)                                                                            |
| **TC-UI-03, TC-UI-04** | `02_CompraSauceDemo.feature` *(Flujo 1)*     | Compra dinámica del producto más económico y más costoso con validación matemática (`Subtotal + Impuesto = Total`)                         |
| **TC-UI-05, TC-UI-06** | `03_CarritoValidaciones.feature` *(Flujo 2)* | Gestión dinámica del carrito agregando 3 productos, eliminando el producto de mayor precio y validación de campos obligatorios en checkout |

---

## 3. Matriz de Casos de Prueba — Automatización API (Restful Booker)

| ID Caso       | Endpoint               | Escenario y Condición de Prueba                                                                                      | Tipo de Prueba        | Técnica ISTQB                                        | Datos de Prueba                                                                                              | Resultado Esperado                                                                                                 | Prioridad / ¿Automatizado? |
|:--------------|:-----------------------|:---------------------------------------------------------------------------------------------------------------------|:----------------------|:-----------------------------------------------------|:-------------------------------------------------------------------------------------------------------------|:-------------------------------------------------------------------------------------------------------------------|:---------------------------|
| **TC-API-01** | `POST /auth`           | Generación exitosa de token con credenciales administrativas válidas.                                                | Positivo / Funcional  | Partición de Equivalencia (Clase válida)             | `username`: `"admin"`<br>`password`: `"password123"`                                                         | Status `200 OK`, tiempo `< 2000ms` y retorno de propiedad `token` válida almacenada en `environment.json`.         | **Crítica (9) — Sí**       |
| **TC-API-02** | `POST /auth`           | Intento de autenticación con credenciales incorrectas, vacías o nulas.                                               | Negativo / Funcional  | Partición de Equivalencia + Predicción de Errores    | `username`: `""` / `null` / `"invalido"`                                                                     | Debe retornar `401 Unauthorized` o `400 Bad Request` sin generar token                                             | **Alto (6)  -  No**        |
| **TC-API-03** | `POST /booking`        | Creación de reserva completa y captura dinámica de `bookingid`.                                                      | Positivo / Funcional  | Partición de Equivalencia + Contrato JSON            | Body JSON completo (`firstname`, `lastname`, `totalprice`, `depositpaid`, `bookingdates`, `additionalneeds`) | Status `200 OK`, tiempo `< 2000ms`, estructura JSON válida y coincidencia exacta entre datos enviados y recibidos. | **Crítica (9) — Sí**       |
| **TC-API-04** | `GET /booking/{id}`    | Consulta de la reserva creada utilizando el `{{bookingid}}` dinámico.                                                | Positivo / Funcional  | Prueba de Transición de Estado (Estado: Creada)      | `{{bookingid}}` generado en TC-API-03                                                                        | Status `200 OK` y datos consistentes con los registrados en la creación.                                           | **Crítica (9) — Sí**       |
| **TC-API-05** | `PUT /booking/{id}`    | Actualización completa de datos de la reserva enviando autorización `Cookie: token={{token}}`.                       | Positivo / De Negocio | Transición de Estado + Tabla de Decisión             | Body JSON actualizado + Header `Cookie` válido                                                               | Status `200 OK` y respuesta reflejando los nuevos valores actualizados.                                            | **Crítica (9) — Sí**       |
| **TC-API-06** | `GET /booking/{id}`    | Consulta posterior para confirmar que los cambios se guardaron correctamente tras ejecutar la actualización (`PUT`). | Positivo / Funcional  | Prueba de Transición de Estado                       | `{{bookingid}}` actualizado                                                                                  | Status `200 OK` confirmando que los cambios se actualizaron correctamente en el servidor.                          | **Crítica (9) — Sí**       |
| **TC-API-07** | `DELETE /booking/{id}` | Eliminación de la reserva de prueba con token válido.                                                                | Positivo / De Negocio | Prueba de Transición de Estado (Estado: Eliminada)   | `{{bookingid}}` + Header `Cookie` válido                                                                     | Status `201 Created` confirmando la eliminación del recurso sin dejar basura en ambiente.                          | **Crítica (9) — Sí**       |
| **TC-API-08** | `GET /booking/{id}`    | Consulta de la reserva previamente eliminada para confirmar borrado definitivo.                                      | Negativo / Funcional  | Prueba de Transición de Estado (Recurso inexistente) | `{{bookingid}}` eliminado en TC-API-07                                                                       | Status `404 Not Found` con respuesta controlada `"Not Found"`.                                                     | **Crítica (9) — Sí**       |

### 3.1 Trazabilidad hacia Peticiones a Automatizar en Postman (api/collection.json)

* **TC-API-01:** Petición `POST Crear Token`
* **TC-API-03:** Petición `POST Crear Reserva`
* **TC-API-04:** Petición `GET Consultar Reserva`
* **TC-API-05:** Petición `PUT Actualizar Reserva`
* **TC-API-06:** Petición `GET Validar Actualización`
* **TC-API-07:** Petición `DELETE Eliminar Reserva`
* **TC-API-08:** Petición `GET Validar Reserva Eliminada`

---

## 4. Justificación de Priorización para Automatización

Siguiendo el principio **ISTQB de Pruebas Basadas en el Riesgo**, se priorizó automatizar los casos **TC-UI-01, TC-UI-03
a TC-UI-06** y **TC-API-01, TC-API-03 a TC-API-08** por tres razones técnicas:

1. **Protección de los flujos más críticos del negocio (Riesgos Críticos y Altos):** Cubren directamente el proceso
   completo de compra, la exactitud en el cálculo financiero (`Subtotal + Impuesto = Total`) y el ciclo de vida CRUD
   completo de reservas, donde cualquier fallo impacta directamente al usuario final o los datos del sistema.
2. **Repetibilidad sin intervención manual:** Gracias al uso de selección dinámica por precios en la interfaz web y al
   manejo dinámico del `bookingid` con limpieza de datos (`DELETE`) en la API, estas pruebas pueden ejecutarse una y
   otra vez en futuras regresiones sin depender de datos fijos ni intervención manual.
3. **Estabilidad y claridad en los resultados:** Los escenarios negativos de excepción o borde (TC-UI-02 con usuario
   bloqueado y TC-API-02 con credenciales inválidas en /auth) se documentan en la matriz de diseño como casos
   manuales/exploratorios para evitar bloqueos y mantener la suite automatizada principal enfocada en los flujos
   críticos requeridos.
