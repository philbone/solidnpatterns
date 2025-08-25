Ejemplo que viola el SRP

Escenario
Imagina una clase Usuario que:

Almacena datos del usuario.
Valida el formato de su email.
Guarda el usuario en una base de datos.
Envía un email de bienvenida.

Problemas:

Si cambia la lógica de validación, de persistencia o de envío de emails, la clase Usuario debe modificarse.
Tiene múltiples razones para cambiar, lo que la hace frágil y difícil de mantener.

