# U11 - Post-Contenido 1: Refactorización Avanzada

## Objetivo

Identificar y solucionar code smells de tipo Bloater (Long Method, Large Class, Primitive Obsession) aplicando las técnicas de *Extract Method*, *Extract Class* e introducción de *Value Objects*.

## Técnicas Aplicadas

1. **Value Object (Eliminar Primitive Obsession)**:
   Se agrupó la lista de parámetros primitivos del cliente en la clase `DatosCliente`, y la dirección en `Direccion`. Ambas clases son inmutables e incluyen sus lógicas de validación en el constructor.

2. **Extract Method (Eliminar Long Method)**:
   Se dividió el método gigante `procesarPedido()` en tareas manejables con una única responsabilidad (`calcularTotal`, `aplicarDescuento`, `persistirPedido`).

3. **Extract Class (Separar Responsabilidades / ISP / SRP)**:
   Se movió la lógica de notificación a su propia clase `NotificacionService`, ya que no le correspondía a `PedidoService` enviar emails. Se inyectó por constructor para favorecer la inversión de dependencias y el testeo unitario.

## Métricas Comparativas SonarQube

| Métrica | Antes de Refactorizar | Después de Refactorizar |
| --- | --- | --- |
| **Complejidad Ciclomática (CC)** | `procesarPedido` = 12 | `procesarPedido` = 1, `aplicarDescuento` = 2, `calcularTotal` = 1 |
| **Code Smells (total)** | 8+ | 0-1 (Según configuración) |
| **TDR (Technical Debt Ratio)** | ~1.5% | < 0.5% |
| **Lineas de procesarPedido** | > 30 líneas | 8 líneas |

![alt text](image.png)
![sonar](a.png)