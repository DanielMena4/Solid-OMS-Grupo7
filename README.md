# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 7
- Integrantes:
  - Josue Ayala
  - Daniel Mena
  - Santiago Pilamunga
  - 

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante
la aplicación de los cinco principios SOLID, conservando su
comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP       |OrderService contiene la lógica de generación de facturas y de notificaciones.|Se trasladaron estas responsabilidades a InvoiceGenerator y a OrderNotificationService.|El formato de las facturas y las notificaciones de ordenes puede cambiar sin modificar OrderService.|
| OCP       |DiscountCalculator elegía el porcentaje con una cadena if/else por tipo de cliente; cada nuevo descuento obligaba a modificar la lógica de cálculo.|Se creó la interfaz DiscountPolicy con una implementación por política (RegularDiscount, PremiumDiscount, NoDiscount, VipDiscount). DiscountCalculator busca la política registrada en un mapa y aplica un único cálculo; las políticas se registran en DiscountPolicies.|Se agregó el descuento VIP del 20 % creando una clase y registrándola, sin modificar DiscountCalculator. Futuras políticas se incorporan igual, reduciendo el riesgo de regresiones.|
| LSP       |El contrato de Payment garantizaba el cobro inmediato del monto completo, pero DeferredPayment retornaba cero, obligando a OrderService a utilizar instanceof para tratar el pago diferido.|Se redefinió el contrato de pay() para devolver el monto cobrado inmediatamente según la modalidad de pago. CreditCardPayment devuelve el monto completo y DeferredPayment devuelve cero. Se eliminó instanceof de OrderService mediante una llamada polimórfica a payment.pay(amount).|Ambas modalidades de pago pueden sustituirse sin afectar la corrección del programa, conservando las reglas de negocio y evitando tratamientos especiales por tipo concreto.|
| ISP       |NotificationService agrupaba sendEmail, sendSMS y sendPush. EmailNotification estaba obligada a implementar SMS y Push lanzando UnsupportedOperationException, y OrderNotificationService dependía de tres operaciones aunque solo usa sendEmail.|Se segregó el contrato en EmailSender, SmsSender y PushSender, una interfaz por canal. EmailNotification implementa solo EmailSender y OrderNotificationService depende únicamente de EmailSender. Se eliminó NotificationService.|Cada consumidor depende solo de lo que usa y ninguna implementación ofrece capacidades que no soporta. Los canales pueden evolucionar por separado: un cambio en SMS o Push ya no afecta a la confirmación por correo.|
| DIP       |OrderService (lógica de negocio) creaba directamente MemoryOrderRepository, un detalle técnico de almacenamiento; cambiar el almacenamiento obligaba a modificar OrderService.|Se creó la interfaz OrderRepository (save y find, find devuelve null si no existe). MemoryOrderRepository la implementa y OrderService la recibe por constructor; Main elige la implementación. Se agregó ListOrderRepository como repositorio alternativo.|OrderService funciona con cualquier repositorio que respete el contrato. Se demostró la sustitución con ListOrderRepository sin modificar OrderService, y el almacenamiento se puede probar de forma aislada.|

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | PASS |

Compilación de la aplicación y de todas las pruebas (con la carpeta `out` vacía):

```sh
mkdir out
javac -d out -sourcepath src src/Main.java
javac -cp out -d out -sourcepath src test/OrderManagementTest.java test/DiscountPolicyTest.java test/NotificationScenarioTest.java test/RepositorySubstitutionTest.java
```

| Clase de prueba | Contenido | Resultado esperado |
|---|---|---|
| OrderManagementTest | 8 pruebas originales + 8 de LSP + 5 de VIP | `Passed: 21` |
| DiscountPolicyTest | Escenarios de OCP | `Passed: 4` |
| NotificationScenarioTest | Escenarios de ISP | `Passed: 3` |
| RepositorySubstitutionTest | Escenarios de DIP | `Passed: 6` |


### 4.1. Escenarios adicionales de OCP (descuentos)

```sh
javac -cp out -d out -sourcepath src test/DiscountPolicyTest.java
java -cp out DiscountPolicyTest
```

| Cliente | Original | Descuento | Final |
|---|---:|---:|---:|
| REGULAR | 10000 | 5 % | 9500 |
| PREMIUM | 10000 | 10 % | 9000 |
| OTHER | 10000 | 0 % | 10000 |
| VIP | 10000 | 20 % | 8000 |

Al finalizar correctamente aparece `Passed: 4`.

### 4.2. Escenarios adicionales de LSP y VIP (pagos)

```sh
java -cp out OrderManagementTest
```

El contrato de `Payment.pay()` devuelve el monto cobrado inmediatamente, entre cero y el total del pedido. `OrderService` utiliza ambas modalidades sin comprobaciones de tipo concreto.

| Modalidad | Total del pedido | Cobro inmediato | Saldo pendiente |
|---|---:|---:|---:|
| CreditCardPayment | 10000 | 10000 | 0 |
| DeferredPayment | 10000 | 0 | 10000 |
| CreditCardPayment con VIP | 8000 | 8000 | 0 |
| DeferredPayment con VIP | 8000 | 0 | 8000 |

Para cada modalidad se verifica el cobro inmediato, el pedido almacenado, la factura y la notificación. Se conservan las 8 pruebas originales.

| Categoría | Aprobadas |
|---|---:|
| Pruebas originales de regresión | 8 |
| Pruebas adicionales de LSP | 8 |
| Pruebas adicionales de VIP | 5 |
| Total | 21 |

Al finalizar correctamente aparece `Passed: 21`.

### 4.3. Escenarios adicionales de ISP (confirmaciones)

```sh
java -cp out NotificationScenarioTest
```

| Pedido | Cliente | Pago | Cobro inmediato | Notificación |
|---|---|---|---:|---|
| A01 | REGULAR | Inmediato | 9500 | `EMAIL: Order confirmed: A01` |
| A02 | PREMIUM | Diferido | 0 | `EMAIL: Order confirmed: A02` |
| A03 | VIP | Inmediato | 8000 | `EMAIL: Order confirmed: A03` |

Se muestran las tres facturas y las tres confirmaciones por correo. Al finalizar correctamente aparece `Passed: 3`.

### 4.4. Escenarios adicionales de DIP (repositorios)

```sh
java -cp out RepositorySubstitutionTest
```

Se ejecutan los mismos escenarios con ambas implementaciones de `OrderRepository`, sin modificar `OrderService`.

| Escenario | MemoryOrderRepository | ListOrderRepository |
|---|---|---|
| Pedido procesado | PASS | PASS |
| Pedido almacenado y consultado | PASS | PASS |
| Pedido inexistente devuelve null | PASS | PASS |

Al finalizar correctamente aparece `Passed: 6`.

## 5. Conclusión grupal

La mejora más significativa fue la aplicación de DIP, porque OrderService dejó de crear su almacenamiento y pasó a depender de la abstracción OrderRepository. Esto permitió sustituir MemoryOrderRepository por ListOrderRepository sin modificar la lógica de negocio y probar el procesamiento de forma aislada. Junto con OCP, que permitió agregar el descuento VIP sin cambiar el cálculo, LSP, que eliminó el tratamiento especial por tipo de pago, e ISP, que redujo las dependencias de notificación, el sistema quedó más extensible y fácil de mantener, conservando las pruebas originales.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
