# ConcurrenciaParalelismo



Johan Sebastian Palechor Montañez // 
Cristian Andres Penagos Simanca


1. ¿Qué diferencia existe entre paralelismo y concurrencia?

- Paralelismo:
  Es cuando varias tareas se ejecutan al mismo tiempo realmente, generalmente usando múltiples núcleos del procesador.

  Ejemplo:
    4 hilos sumando números al mismo tiempo.

- Concurrencia:
  Es cuando varias tareas comparten recursos y se coordinan, aunque no necesariamente se ejecuten exactamente al mismo tiempo.

  Ejemplo:
    Varios clientes accediendo a una cuenta bancaria.

2. ¿Qué problema ocurre cuando varios hilos acceden al mismo recurso?

  Puede ocurrir inconsistencia en los datos, porque varios hilos pueden leer o modificar el recurso al mismo tiempo.

  Esto puede producir resultados incorrectos o inesperados.

3. ¿Qué es una condición de carrera (Race Condition)?

  Una condición de carrera ocurre cuando dos o más hilos acceden a un mismo recurso simultáneamente y el resultado depende del orden de ejecución.

  Ejemplo:

  Si dos hilos retiran dinero al mismo tiempo, ambos pueden ver el mismo saldo y retirarlo, generando saldo negativo.

4. ¿Por qué es importante sincronizar el acceso a recursos compartidos?

La sincronización es importante porque:

  - Evita condiciones de carrera
  - Mantiene integridad de los datos
  - Garantiza consistencia en el sistema
  - Permite que los hilos accedan a los recursos de forma ordenada y segura









