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

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
