En Java, los enum tienen propiedades especiales que los hacen ideales para implementar un Singleton:

La JVM garantiza que un enum tiene una única instancia por valor.

Son thread-safe automáticamente.

No permiten la creación de nuevas instancias vía reflexión.

Manejan correctamente la serialización sin necesidad de código extra.

Por estas razones, muchos desarrolladores consideran que el Singleton con enum es la forma más sencilla y robusta en Java.