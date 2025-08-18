------------------------------------------------------------------------
This is the project README file. Here, you should describe your project.
Tell the reader (someone who does not know anything about this project)
all they need to know. The comments should usually include at least:
------------------------------------------------------------------------

PROJECT TITLE:
PURPOSE OF PROJECT:
VERSION or DATE:
HOW TO START THIS PROJECT:
AUTHORS:
USER INSTRUCTIONS:

El Principio de Segregación de Interfaces (ISP) —parte de SOLID— establece que:

"Ningún cliente debería depender de interfaces que no usa."

En otras palabras: Las interfaces no deben ser 'gordas' (con muchos métodos), sino mínimas y específicas para cada necesidad.

Dividir interfaces grandes en otras más pequeñas y cohesivas, evitando que las clases implementen métodos irrelevantes.

Explicación
Imagina un smartphone con un puerto USB multifunción (carga, audio, video, datos). Según el ISP, sería mejor:

Varias interfaces pequeñas (ICargable, ITransferenciaDatos, IConexiónAudio)

En lugar de una interfaz gigante IUSB con todos los métodos posibles.

Así, un dispositivo de solo carga (ej: powerbank) no necesita implementar métodos de audio o video.