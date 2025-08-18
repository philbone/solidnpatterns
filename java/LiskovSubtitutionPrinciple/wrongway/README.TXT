Para entender el Principio de Sustitución de Liskov (LSP)
usaremos un ejemplo clásico con figuras geométricas, donde violar el LSP lleva a paradojas.

Problema:
Al usar un Cuadrado como si fuera un Rectangulo, el método setAncho() también cambia la altura,
rompiendo el comportamiento esperado. Esto viola el LSP.
