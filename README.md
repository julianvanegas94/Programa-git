<<<<<<< HEAD
# Sistema de Gestión de Citas Médicas (SGCM)

Versión funcional para la evidencia de codificación SENA.

Repositorio:
https://github.com/julianvanegas94/Programa-git.git

## Tecnologías
- Java 17
- Maven
- Jakarta Servlet 6.0
- JSP 3.1
- Apache Tomcat 10.1+
- MySQL 8+
- MySQL Connector/J

Tomcat 10.1 implementa Servlet 6.0 y Jakarta Pages 3.1. MySQL Connector/J se incorpora mediante Maven.

## Funcionalidades
- Registro real de pacientes en MySQL.
- Inicio de sesión real contra MySQL.
- Sesión HTTP.
- Agendar cita real.
- Validación de conflicto de fecha/hora.
- Consulta de citas del paciente.
- Cancelación de cita.
- Registro de disponibilidad médica.
- Formularios JSP/HTML.
- Servlets con GET y POST.
- Versionamiento Git/GitHub.

## Instalación
1. Instalar JDK 17, Maven, MySQL 8+ y Tomcat 10.1+.
2. Crear la base de datos ejecutando `sql/sgcm.sql` en MySQL.
3. Si tu MySQL usa usuario/contraseña diferentes de `root`/vacío, editar:
   `src/main/java/com/sgcm/util/ConexionBD.java`
4. Abrir el proyecto Maven en NetBeans o IntelliJ.
5. Configurar Tomcat 10.1 como servidor.
6. Ejecutar `mvn clean package`.
7. Desplegar `target/sgcm.war`.
8. Abrir `http://localhost:8080/sgcm/`.

## Usuario de prueba
Correo: admin@sgcm.local
Contraseña: 123456

## Prueba recomendada
1. Registrar un paciente.
2. Iniciar sesión con el paciente.
3. Agendar una cita.
4. Entrar a "Consultar mis citas".
5. Cancelar la cita.
6. Probar nuevamente el mismo horario.
7. Probar "Gestionar disponibilidad" con un usuario autenticado.

## Git
git clone https://github.com/julianvanegas94/Programa-git.git
git checkout -b desarrollo-sgcm
git add .
git commit -m "SGCM funcional con MySQL, CRUD de citas, Servlets y JSP"
git push origin desarrollo-sgcm

## Importante
No subir contraseñas reales de producción al repositorio. Para un proyecto académico local se usa la configuración de desarrollo indicada arriba.
=======
# Programa-git
>>>>>>> fd577badb001bfbbb2c30faff198b9607c987792
