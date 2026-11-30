# 💡 Feedback y Conclusiones

**Autora:** Andrea Chaparro (ISTQB Certified Tester Foundation Level 4.0)  
Respuestas de análisis técnico y retrospectiva de calidad correspondientes a la **Sección 4.3.6** de la prueba técnica
QA.

---

## 1. ¿Cuál fue el principal riesgo identificado?

El principal riesgo técnico identificado en los sistemas bajo prueba fue la **falta de validación de reglas de negocio e
inconsistencia en los códigos de respuesta HTTP en la API Restful Booker**, evidenciado en dos hallazgos:

* El endpoint `POST /booking` permite crear reservas con fecha de salida (`checkout`) anterior a la fecha de entrada (
  `checkin`) respondiendo `200 OK` (**BUG-04**), comprometiendo la integridad de los datos.
* El endpoint `POST /auth` responde `200 OK` ante credenciales inválidas, vacías o nulas en lugar de `401 Unauthorized`
  o `400 Bad Request` (**BUG-01**).

A nivel de automatización UI, el mayor riesgo mitigado fue la **fragilidad por datos fijos y errores de precisión de
punto flotante** (`Item total: $57.980000000000004` — **BUG-02**), lo cual se resolvió mediante selección dinámica de
productos por precio, esperas explícitas (`WebDriverWait`) y redondeo controlado a dos decimales con `BigDecimal`.

---

## 2. ¿Qué pruebas considera prioritarias para una regresión?

Siguiendo el principio **ISTQB de Pruebas Basadas en el Riesgo**, una suite de regresión (*Smoke + Core Regression*)
debe priorizar los flujos de mayor impacto operativo y financiero:

* **En UI (SauceDemo):**
    1. Autenticación exitosa con usuario estándar (`standard_user`).
    2. Ordenamiento y selección dinámica de productos por precio (extremos de menor y mayor valor).
    3. Validación matemática exacta del checkout (`Subtotal + Impuesto = Total`) y confirmación de la orden.
    4. Gestión dinámica del carrito (eliminación del ítem más costoso) y validación de bloqueo en checkout cuando faltan
       datos obligatorios.
* **En API (Restful Booker):**
    1. Generación dinámica de `token` (`POST /auth`) y ciclo CRUD completo encadenado (`POST` → `GET` → `PUT` → `GET` →
       `DELETE` → `GET 404`) validando estructura JSON, códigos HTTP y tiempos de respuesta (`< 2000 ms`).

---

## 3. ¿Qué pruebas adicionales automatizaría?

* **En UI (SauceDemo):**
    * Escenarios negativos y de resiliencia con los demás perfiles provistos por la plataforma (`locked_out_user`,
      `problem_user`, `error_user` y `performance_glitch_user`) para verificar el manejo de bloqueos, imágenes rotas y
      degradación de tiempos.
    * Persistencia del carrito al recargar la página o cerrar sesión, y navegación inversa desde el checkout hacia el
      inventario.
* **En API (Restful Booker):**
    * Validaciones negativas de reglas de negocio (como el rechazo de fechas incoherentes `checkout < checkin` y
      credenciales inválidas en `/auth`).
    * Actualización parcial de recursos (`PATCH /booking/{id}`), filtros de búsqueda por parámetros (
      `GET /booking?firstname=...`) y pruebas negativas de autorización (intentos de
      `PUT` y `DELETE` sin token o con token inválido esperando `403 Forbidden`).

---

## 4. ¿Qué oportunidades de mejora identifica en la solución desarrollada?

* **Externalizar los datos de prueba de usuario (`Scenario Outline / Examples`):** Actualmente los datos del
  formulario de compra (`Andrea`, `Chaparro`, `150001`) están escritos dentro de los escenarios `.feature`; se podría
  usar `Scenario Outline` con tablas `Examples` para probar múltiples combinaciones de
  datos sin duplicar pasos.
* **Parametrizar los datos de prueba en la colección de Postman:** Aunque el `token`, el `bookingid` y la `url` ya están
  en
  variables de entorno, los datos de creación y actualización de la reserva (`firstname`, `lastname`, `totalprice`)
  están
  escritos fijos en el `Body`; se podrían mover también a variables de entorno para
  probar múltiples reservas distintas sin editar manualmente cada petición.
* **Separar mejor las pruebas negativas en la ejecución automatizada:** Automatizar los escenarios negativos
  documentados (`locked_out_user` en SauceDemo y validación de códigos de error en `/auth` o fechas incoherentes en
  `/booking` mediante etiquetas `@negativo` en Cucumber o carpetas separadas en Postman) para ejecutarlos de forma
  independiente sin bloquear el flujo principal.

---

## 5. Si estas pruebas fueran llevadas a un proyecto real, ¿qué mejoraría de la estrategia propuesta?

1. **Integración en el flujo de entregas del equipo (CI/CD):** Conectaría la ejecución automática de las pruebas de humo
   y regresión (tanto UI como API) cada vez que los desarrolladores suban cambios nuevos al repositorio, para detectar
   fallos tempranos antes de pasar a producción.
2. **Pruebas de carga y rendimiento antes de salir a producción:** En un entorno real con cientos de usuarios
   simultáneos, complementaría las validaciones funcionales con pruebas de rendimiento (por ejemplo, con JMeter) para
   asegurar que la aplicación y los servicios no se vuelvan lentos bajo alta demanda.
3. **Ambiente y datos de prueba exclusivos para QA:** Trabajaría sobre un ambiente exclusivo de pruebas (separado de
   producción) con datos propios por usuario o flujo, para evitar que las pruebas de varias personas se crucen o dañen
   los datos entre sí.
4. **Seguimiento formal del ciclo de vida de defectos y pruebas de confirmación (*Re-testing*):** Gestionaría cada
   defecto hallado en una herramienta centralizada (como Jira o Azure DevOps) para dar seguimiento con el equipo de
   desarrollo y ejecutar pruebas de confirmación una vez corregidos.
