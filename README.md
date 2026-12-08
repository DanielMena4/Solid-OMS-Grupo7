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
| ISP       |                        |                       |                    |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | PASS |
| Ocho pruebas de regresión originales | PASS |
| Descuento VIP del 20 % | PASS |
| Pago inmediato y diferido | PASS |
| Generación de facturas y notificaciones | PASS |
| Funcionamiento con un repositorio alternativo | |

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