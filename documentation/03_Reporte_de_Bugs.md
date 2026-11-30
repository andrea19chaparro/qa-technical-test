# 🐞 Reporte de Hallazgos (Gestión de Defectos ISTQB)

**Autora:** Andrea Chaparro (ISTQB Certified Tester Foundation Level 4.0)   
**Fecha:** 30 de noviembre 2026  
Documentación formal de los defectos detectados durante la ejecución dinámica y análisis técnico de las pruebas de
software sobre **Restful Booker (API)** y **SauceDemo (UI)**, cumpliendo todos los atributos requeridos por la **Sección
4.3.5** y el
estándar **ISTQB CTFL v4.0**.

---

## BUG-01: Endpoint `POST /auth` retorna código HTTP `200 OK` ante credenciales inválidas, vacías o nulas

* **ID:** `BUG-01`
* **Título:** El servicio de autenticación (`POST /auth`) responde con código HTTP `200 OK` en lugar de
  `401 Unauthorized` o `400 Bad Request` cuando se envían credenciales incorrectas, vacías o nulas.
* **Severidad:** Media
* **Ambiente:** Restful Booker API (`https://restful-booker.herokuapp.com/auth`)
* **Entorno:** Postman Desktop en Windows 11.
* **Estado:** Abierto
* **ID Caso:** TC-API-02

### Descripción

Durante la ejecución de pruebas negativas basadas en la experiencia (Predicción de errores) sobre el recurso de
autenticación `/auth`, se
evidenció que al enviar combinaciones de usuario y contraseña incorrectos, cadenas vacías (`""`) o valores `null`, el
servicio no genera un
token de acceso, pero devuelve erróneamente un código de estado HTTP **`200 OK`** acompañado del cuerpo
`{"reason": "Bad credentials"}`.  
**Análisis técnico:** Este comportamiento incumple el estándar del protocolo HTTP para servicios REST. Cualquier cliente
consumidor o sistema de monitoreo que valide únicamente el rango de respuesta exitosa (`2xx`) interpretará un fallo de
autenticación como una petición exitosa.

### Pasos para reproducir

1. Abrir **Postman** y configurar una petición `POST` hacia `https://restful-booker.herokuapp.com/auth`.
2. Configurar el header `Content-Type: application/json`.
3. Enviar en el cuerpo (`Body` en formato raw JSON) cualquiera de los siguientes datos de prueba:
    * Credenciales incorrectas: `{"username": "admin_error", "password": "wrong"}`
    * Campos vacíos: `{"username": "", "password": ""}`
    * Campos nulos: `{"username": null, "password": null}`
    * Campo vacío y campo nulo: `{"username": "", "password": null}`
4. Ejecutar la petición con **Send** y observar el código de estado HTTP y la respuesta.

### Resultado Esperado

* **Status Code:** `401 Unauthorized` (para credenciales incorrectas) o `400 Bad Request` (para campos vacíos o nulos),
  sin generación de token.

### Resultado Actual

* **Status Code:** `200 OK`
* **Body:** `{"reason": "Bad credentials"}`

### Evidencia

* Ver adjunto/imagen en: `reports/api-report/bugs/` (`evidencia_bug01_auth_200ok.png`).

---

## BUG-02: Error de precisión flotante en el cálculo de `Item total` (`$57.980000000000004`) en SauceDemo

* **ID:** `BUG-02`
* **Título:** El resumen de compra (`Checkout: Overview`) muestra el `Item total` con exceso de cifras decimales (
  `$57.980000000000004`) por falta de redondeo a dos decimales.
* **Severidad:** Media
* **Ambiente:** SauceDemo Web (`https://saucedemo.com`)
* **Entorno:** Navegador Google Chrome en Windows 11.
* **Estado:** Abierto
* **ID Caso:** TC-UI-04

### Descripción

Al seleccionar combinaciones específicas de productos (como los extremos de menor y mayor precio en el Flujo 1:
`$7.99 + $49.99`), la interfaz web realiza una suma directa de números decimales sin aplicar
redondeo monetario estándar a dos decimales, desplegando en pantalla **`Item total: $57.980000000000004`** en lugar de
`$57.98`.  
**Análisis técnico:** Este defecto afecta la claridad visual y la confianza del usuario final en el resumen financiero
de compra, y obligó a implementar redondeo controlado con `BigDecimal` a dos decimales en la automatización UI para
validar la regla matemática exacta (`Subtotal + Impuesto = Total`).

### Pasos para reproducir

1. Ingresar a `https://saucedemo.com` con el usuario `standard_user` y contraseña `secret_sauce`.
2. Ordenar el catálogo por precio (`Price (low to high)`).
3. Agregar al carrito el producto más económico (`Sauce Labs Onesie` — `$7.99`) y el producto más costoso (
   `Sauce Labs Fleece Jacket` — `$49.99`).
4. Hacer clic en el carrito, presionar **Checkout**, completar los datos obligatorios (`First Name`, `Last Name`,
   `Postal Code`) y presionar **Continue**.
5. Observar el campo **`Item total`** en la pantalla `Checkout: Overview`.

### Resultado Esperado

* El campo debe mostrarse redondeado y formateado estrictamente a dos cifras decimales: **`Item total: $57.98`**.

### Resultado Actual

* La aplicación despliega en pantalla: **`Item total: $57.980000000000004`**.

### Evidencia

* Captura de pantalla registrada dentro del reporte HTML de Cucumber (`reports/ui-report/ui-cucumber-report.html`) y en
  `reports/ui-report/bugs/` (`evidencia_bug02_punto_flotante.png`).

---

## BUG-03: Endpoint `DELETE /booking/{id}` responde con código HTTP `201 Created` en lugar de `200 OK o 204 No Content`

* **ID:** `BUG-03`
* **Título:** La operación de eliminación de reserva (`DELETE /booking/{id}`) retorna código HTTP `201 Created` en lugar
  de un código estándar de eliminación (`200 OK` o `204 No Content`).
* **Severidad:** Baja
* **Ambiente:** Restful Booker API (`https://restful-booker.herokuapp.com/booking/{{bookingid}}`)
* **Entorno:** Postman Desktop en Windows 11.
* **Estado:** Abierto
* **ID Caso:** TC-API-07

### Descripción

Al eliminar una reserva existente mediante el método `DELETE` enviando un token válido en la cabecera `Cookie`, el
servicio elimina correctamente el registro de la base de datos, pero responde con el código HTTP **`201 Created`**.  
**Análisis técnico:** De acuerdo con las especificaciones estándar del protocolo HTTP, el código
`201 Created` indica la creación exitosa de un nuevo recurso, mientras que una eliminación exitosa debe responder con
`200 OK` (si devuelve cuerpo) o `204 No Content` (si no devuelve cuerpo).

### Pasos para reproducir

1. Generar un token válido mediante `POST https://restful-booker.herokuapp.com/auth`.
2. Crear una reserva válida mediante `POST https://restful-booker.herokuapp.com/booking` y obtener su `bookingid`.
3. Enviar una petición `DELETE` hacia `https://restful-booker.herokuapp.com/booking/{bookingid}` incluyendo el header
   `Cookie: token={token}`.
4. Verificar el código de estado HTTP retornado por el servidor.

### Resultado Esperado

* **Status Code:** `200 OK` o `204 No Content`.

### Resultado Actual

* **Status Code:** `201 Created` con cuerpo `Created`.

### Evidencia

* Ver adjunto/imagen en: `reports/api-report/bugs/` (`evidencia_bug03_eliminar_reserva.png`).

---

## BUG-04: Endpoint `POST /booking` permite crear reservas con fecha de salida anterior a la fecha de entrada

* **ID:** `BUG-04`
* **Título:** El servicio de creación de reservas (`POST /booking`) acepta rangos de fechas incoherentes (`checkout`
  anterior al `checkin`) y responde con estado `200 OK` en lugar de rechazar la solicitud.
* **Severidad:** Alta
* **Ambiente:** Restful Booker API (`https://restful-booker.herokuapp.com/booking`)
* **Entorno:** Postman Desktop en Windows 11.
* **Estado:** Abierto
* **ID Caso:** TC-API-03

### Descripción

Durante la ejecución de pruebas negativas basadas en la experiencia (predicción de errores) y de reglas de negocio sobre
la creación de reservas, se envió una petición
`POST /booking` con una fecha de ingreso (`checkin`: `"2026-12-31"`) posterior a la fecha de salida (`checkout`:
`"2026-12-05"`). El servidor procesó la solicitud sin aplicar validaciones cronológicas, creó exitosamente el registro (
`bookingid: 1589`) y respondió con estado HTTP **`200 OK`**.  
**Análisis técnico:** Esta falta de validación en el backend compromete la integridad lógica de los datos de reserva,
permitiendo almacenar estancias con duración negativa que pueden generar fallos en cálculos de facturación,
disponibilidad o reportes posteriores.

### Pasos para reproducir

1. Abrir **Postman** y configurar una petición `POST` hacia `https://restful-booker.herokuapp.com/booking`.
2. Configurar los headers `Content-Type: application/json` y `Accept: application/json`.
3. Enviar en el `Body` (raw JSON) una reserva donde `checkout` sea cronológicamente anterior a `checkin`:
   ```json
   {
       "firstname": "Andrea",
       "lastname": "Chaparro",
       "totalprice": 250000,
       "depositpaid": true,
       "bookingdates": {
           "checkin": "2026-12-31",
           "checkout": "2026-12-05"
       },
       "additionalneeds": "Desayuno incluido"
   }
   ```
4. Ejecutar la petición con **Send** y observar el código de estado HTTP y la respuesta.

### Resultado Esperado

* **Status Code:** `400 Bad Request` (o `422 Unprocessable Entity`) con un mensaje de error indicando que la fecha de
  `checkout` debe ser posterior a la fecha de `checkin`, sin crear la reserva.

### Resultado Actual

* **Status Code:** `200 OK` y creación efectiva del registro (`"bookingid": 1589`) almacenando `"checkin": "2026-12-31"`
  y `"checkout": "2026-12-05"`.

### Evidencia

* Ver adjunto/imagen en: `reports/api-report/bugs/` (`evidencia_bug04_fechas_invalidas.png`).
