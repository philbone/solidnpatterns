Solución (Cumpliendo SRP)
Dividimos las responsabilidades en clases separadas:

Cada clase tiene una sola responsabilidad:

Usuario: Datos.
ValidadorEmail: Validación.
UsuarioRepositorio: Persistencia.
EmailService: Comunicación.

Fácil mantenimiento, si cambia la forma de guardar usuarios solo modificamos UsuarioRepositorio.
Reutilizable porque el ValidadorEmail puede usarse en otras partes del sistema.
Cumple con Testabilidad, ya que cada componente se prueba de forma aislada.