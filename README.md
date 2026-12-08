# Order Management System – Aplicación de SOLID

## 1. Información del equipo

- Grupo: 7
- Integrantes:
  - Josue Ayala
  - Daniel Mena
  - Santiago Pilamunga

## 2. Objetivo

Mejorar el diseño del proyecto Order Management System mediante la aplicación de los cinco principios SOLID, conservando su comportamiento funcional.

## 3. Aplicación de los principios SOLID

| Principio | Violación identificada | Solución implementada | Beneficio obtenido |
|-----------|------------------------|-----------------------|--------------------|
| SRP | OrderService contiene la lógica de generación de facturas y de notificaciones. | Se trasladaron estas responsabilidades a InvoiceGenerator y a OrderNotificationService. | El formato de las facturas y las notificaciones de órdenes puede cambiar sin modificar OrderService. |
| OCP | DiscountCalculator elegía el porcentaje con una cadena if/else por tipo de cliente; cada nuevo descuento obligaba a modificar la lógica de cálculo. | Se creó la interfaz DiscountPolicy con una implementación por política (RegularDiscount, PremiumDiscount, NoDiscount, VipDiscount). DiscountCalculator busca la política registrada en un mapa y aplica un único cálculo; las políticas se registran en DiscountPolicies. | Se agregó el descuento VIP del 20 % creando una clase y registrándola, sin modificar DiscountCalculator. Futuras políticas se incorporan igual, reduciendo el riesgo de regresiones. |
| LSP | El contrato de Payment garantizaba el cobro inmediato de la totalidad del pedido, pero DeferredPayment retornaba cero. Esto obligaba a OrderService a utilizar instanceof para tratar el pago diferido de manera especial. | Se redefinió el contrato de pay() para devolver el monto cobrado inmediatamente según la modalidad de pago. CreditCardPayment devuelve el monto completo y DeferredPayment devuelve cero. Se eliminó instanceof de OrderService y se utiliza una llamada polimórfica a payment.pay(amount). | Ambas modalidades pueden sustituirse mediante la abstracción Payment sin afectar la corrección del procesamiento de pedidos. Se conservan las reglas de negocio y se reduce el acoplamiento con las clases concretas. |
| ISP | Pendiente | Pendiente | Pendiente |
| DIP | Pendiente | Pendiente | Pendiente |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Almacenamiento de pedidos | PASS |
| Ocho comprobaciones adicionales de LSP | PASS |
| Cinco comprobaciones adicionales de VIP | PASS |
| Funcionamiento con un repositorio alternativo | Pendiente |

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

### 4.2. Escenarios adicionales de LSP

El contrato de Payment establece que, para un monto positivo, el método pay() devuelve el valor cobrado inmediatamente en centavos. Este valor debe encontrarse entre cero y el monto total del pedido.

- CreditCardPayment realiza el cobro inmediato de la totalidad del monto.
- DeferredPayment retorna cero y mantiene la totalidad del monto pendiente de pago.
- OrderService utiliza ambas modalidades sin comprobaciones de tipos concretos.

#### Resultados obtenidos

| Modalidad | Total del pedido | Cobro inmediato | Saldo pendiente |
|---|---:|---:|---:|
| CreditCardPayment | 10000 | 10000 | 0 |
| DeferredPayment | 10000 | 0 | 10000 |
| CreditCardPayment con VIP | 8000 | 8000 | 0 |
| DeferredPayment con VIP | 8000 | 0 | 8000 |

#### Verificación de pedidos sin descuento

| Comprobación | CreditCardPayment | DeferredPayment |
|---|---|---|
| Cobro inmediato correcto | PASS | PASS |
| Pedido almacenado | PASS | PASS |
| Factura generada | PASS | PASS |
| Notificación generada | PASS | PASS |

#### Compilación y ejecución de las pruebas

```sh
javac -d out -sourcepath src src/Main.java
javac -cp out -d out -sourcepath src test/OrderManagementTest.java
java -cp out OrderManagementTest
```

#### Resultados de las pruebas

| Categoría | Pruebas ejecutadas | Pruebas aprobadas |
|---|---:|---:|
| Pruebas originales de regresión | 8 | 8 |
| Pruebas adicionales de LSP | 8 | 8 |
| Pruebas adicionales del descuento VIP | 5 | 5 |
| Total | 21 | 21 |

Resultado obtenido en la terminal:

```text
Passed: 21
```

Las comprobaciones realizadas confirman que se conserva el comportamiento funcional evaluado, incluyendo las refactorizaciones de SRP y OCP.

## 5. Conclusión grupal

La aplicación de los principios SRP, OCP y LSP permitió obtener un sistema con responsabilidades mejor definidas, mayor extensibilidad y menor dependencia de implementaciones concretas. La refactorización del sistema de pagos permitió utilizar diferentes modalidades mediante un contrato común, eliminando tratamientos especiales y conservando las reglas de negocio. Las 21 pruebas exitosas demuestran que los comportamientos evaluados se mantienen después de los cambios. Estas mejoras facilitan el mantenimiento y la incorporación de futuras funcionalidades.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de compilación o ejecución, actualizar dicho archivo.