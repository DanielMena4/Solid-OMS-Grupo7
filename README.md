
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
| OCP       |                        |                       |                    |
| LSP       |                        |                       |                    |
| ISP       |                        |                       |                    |
| DIP       |                        |                       |                    |

## 4. Verificación funcional

| Comprobación | Resultado (PASS / FAIL) |
|--------------|-------------------------|
| Compilación y ejecución | |
| Ocho pruebas de regresión originales | |
| Descuento VIP del 20 % | |
| Pago inmediato y diferido | |
| Generación de facturas y notificaciones | |
| Funcionamiento con un repositorio alternativo | |

## 5. Conclusión grupal

Explica brevemente cuál fue la mejora de diseño más significativa
del proyecto y por qué.

Máximo 100 palabras.

## 6. Instrucciones de ejecución

Consultar el archivo GUIA_EJECUCION.md.

Si la refactorización requiere cambios en los comandos de
compilación o ejecución, actualizar dicho archivo.
