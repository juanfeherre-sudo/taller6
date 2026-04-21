# Diario de Refactorización: La Calculadora SoLiD

Este proyecto es un ejercicio práctico de arquitectura de software que ilustra la evolución de una aplicación de consola en Java, pasando de ser un monolito desorganizado (antipatrón) a una estructura limpia guiada por los principios de diseño **SOLID**.

A continuación, se detalla el viaje y cómo se aplicaron 4 de los 5 principios a lo largo del desarrollo.

---

## Fase 1: El Antipatrón "Objeto Dios" (Todo en una clase)

Comenzamos construyendo la aplicación siguiendo la directriz estricta de tener **todo en una sola clase** (`App.java`). 
*   **El Problema:** La clase imprimía en consola, leía el teclado, controlaba el ciclo `while`, validaba entradas, tenía condicionales `switch` gigantes y además realizaba las matemáticas. 
*   **Diagnóstico:** Era un código espagueti inmanejable. Rompía las reglas básicas de diseño, volviéndose frágil a cualquier cambio (ej. cambiar de consola a interfaz web implicaba reescribir toda la lógica matemática).

---

## Fase 2: Aplicando SRP (Single Responsibility Principle)

> *Una clase debe tener solo una razón para cambiar.*

Para curar el código espagueti, dividimos las responsabilidades en componentes específicos:
*   **`ConsoleMenu`**: Su única tarea es hacer `System.out.println` (presentación).
*   **`InputReader`**: Su única tarea es manejar `Scanner` y parsear texto (I/O).
*   **`AppController`**: Su única tarea es dirigir la orquesta (orquestación).
*   **Operaciones**: Movimos la lógica matemática fuera de la vista del usuario.

---

## Fase 3: Aplicando OCP (Open/Closed Principle)

> *Las entidades de software deben estar abiertas a la extensión, pero cerradas a la modificación.*

Incluso con SRP, agregar una nueva operación (ej. "Potencia") requería modificar el menú y agregar un `case` al `switch` gigante del controlador. Para arreglar esto:
*   Convertimos cada operación matemática (`Suma`, `Resta`, `Division`, etc.) en su propia clase.
*   Hicimos que el `AppController` usara un **Registro Dinámico** (un Mapa de operaciones).
*   **Resultado:** Ahora el menú se dibuja solo y el controlador rutea la ejecución automáticamente sin condicionales `switch`. Para agregar la "Potencia", solo se crea la clase `Potencia` y se registra; el código base permanece *cerrado a modificaciones*.

---

## Fase 4: Aplicando LSP (Liskov Substitution Principle)

> *Los objetos de un programa deberían ser reemplazables por instancias de sus subtipos sin alterar el correcto funcionamiento del programa.*

Nuestras operaciones estaban ocultando "trampas". Si le pasabas un `0` a la división, el programa estallaba con una excepción no prevista. Para solucionarlo y respetar el contrato de sustitución:
*   Agregamos validación estandarizada preventiva. Toda operación adquirió el método `isValid(argumentos)` y `getValidationErrorMessage()`.
*   **Resultado:** El controlador ahora puede preguntar preventivamente si los datos son válidos antes de forzar la ejecución. Ya no hay "crashes" sorpresivos; las subclases matemáticas garantizan comportarse de forma predecible sin fortalecer las precondiciones a espaldas del cliente.

---

## Fase 5: Aplicando ISP (Interface Segregation Principle)

> *Ningún cliente debería verse forzado a depender de métodos que no usa.*

Durante el paso de OCP y LSP, creamos una interfaz general `Operation` que forzaba a las clases a recibir arreglos dinámicos de parámetros (`int... args`), obligando a la clase `Suma` a verificar el tamaño de un arreglo, aunque lógicamente solo necesita dos variables simples `a` y `b`.
*   Para solucionarlo, segregamos la interfaz "gorda" en interfaces puras: **`BinaryOperation`** (exige explícitamente `int a, int b`) y **`UnaryOperation`** (exige `int a`).
*   **Resultado:** Las clases matemáticas quedaron limpias de código basura. El compilador de Java ahora asegura que la Suma siempre recibe exactamente 2 números, simplificando enormemente el código de las operaciones.

---

## Conclusión

A lo largo de este proyecto transformamos un código difícil de probar y mantener en una arquitectura modular altamente cohesiva y poco acoplada. Este proyecto sirve como una plantilla base excelente para entender el valor práctico de aplicar los patrones SOLID en la vida real.
