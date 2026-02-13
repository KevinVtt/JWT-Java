# Proyecto realizado con Spring Boot practicando la utilizacion de JWT.
## En caso de ejecutar el proyecto!
- La ruta para crear usuarios como administrador se encuentra protegida, lo cual debemos quitar ese  acceso para poder crear un nuevo administrador teniendo en cuenta en que la base de datos se encontrará sin ningún tipo de información.
- Dentro del archivo llamado application.properties ubicado dentro de la carpeta resources, debemos modificar las credenciales de la base de datos (username y password) por sus propias credenciales.
- Continúando dentro de ese mismo archivo, deberan modificar la línea.
 ### `spring.jpa.hibernate.ddl-auto=update` 
 por la siguiente 
 ### `spring.jpa.hibernate.ddl-auto=create`

 - Por último, ejecutan el proyecto y les creará la base de datos de manera automática.