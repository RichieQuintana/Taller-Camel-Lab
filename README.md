# Taller-Camel-Lab

**Código fuente**

<img width="1036" height="259" alt="image" src="https://github.com/user-attachments/assets/1bece5ba-cf63-4b31-a461-e9fa8ae8d68e" />

<img width="1467" height="656" alt="image" src="https://github.com/user-attachments/assets/4cdf8120-eae1-478c-a24a-f9c3076e6fc9" />

<img width="1149" height="249" alt="image" src="https://github.com/user-attachments/assets/4c537297-a7b1-4e52-89b5-141ec55f6855" />

**Respuestas a las preguntas de reflexión**
1. ¿Qué representa el patrón "File Transfer"?

El patrón File Transfer es un Enterprise Integration Pattern (EIP) fundamental que usa el sistema de archivos como un canal simple y robusto para mover datos entre dos sistemas (o directorios), siendo ideal para la ingesta de información desde fuentes externas.

2. ¿Qué limitaciones tiene este enfoque?

- Acoplamiento Físico: Requiere que la aplicación tenga acceso directo y compartido al sistema de archivos, lo cual es difícil de gestionar en arquitecturas de microservicios distribuidas.

- Manejo de Bloqueo: Es sensible a problemas de concurrencia y bloqueo de archivos (como los que experimentamos con el error de GenericFile), lo que puede causar fallos si el archivo es grande o está siendo escrito por otro proceso.

- Ausencia de Metadatos: Solo transfiere el contenido del archivo, no la información estructurada o metadatos enriquecidos de un mensaje (como en JMS o Kafka).

3. ¿En qué escenarios reales sería útil?
 
Es útil principalmente para la integración con sistemas heredados (legacy) o aplicaciones de terceros que solo pueden exportar o consumir datos mediante la generación o lectura de archivos en una ubicación determinada. Por ejemplo, un sistema contable que exporta reportes diarios en CSV para ser consumidos por un sistema de reporting moderno.
