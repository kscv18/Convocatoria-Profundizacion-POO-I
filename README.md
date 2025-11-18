# Convocatoria Profundización POO I

## Descripción
Proyecto desarrollado con **Spring Boot** en **Spring Tool Suite** para la gestión de **estudiantes** y **docentes**.  
Permite realizar operaciones de **creación, actualización, eliminación y listado** de registros.

## Tecnologías utilizadas
- Java 21
- Spring Boot 3.5.7
- Spring Data JPA
- Spring Web
- MySQL
- Swagger/OpenAPI (para documentación de API)

## Modelos

### Estudiante (`Student`)
| Atributo | Tipo | Descripción |
|----------|------|-------------|
| `id` | Long | Identificador único generado automáticamente |
| `studentCode` | String | Código del estudiante (único, máximo 15 caracteres) |
| `firstName` | String | Nombres del estudiante |
| `lastName` | String | Apellidos del estudiante |
| `birthDate` | LocalDate | Fecha de nacimiento |
| `documentNumber` | String | Número de documento (único, máximo 20 caracteres) |
| `major` | String | Carrera o área de estudio |
| `bloodType` | String | Tipo de sangre (opcional, máximo 5 caracteres) |
| `email` | String | Correo electrónico (único, máximo 100 caracteres) |
| `phoneNumber` | String | Teléfono (opcional, máximo 15 caracteres) |
| `semester` | int | Semestre actual |
| `enrollmentYear` | int | Año de ingreso |

### Docente (`Professor`)
| Atributo | Tipo | Descripción |
|----------|------|-------------|
| `id` | Long | Identificador único generado automáticamente |
| `professorCode` | String | Código del docente (único, máximo 15 caracteres) |
| `documentType` | String | Tipo de documento |
| `documentNumber` | String | Número de documento (único, máximo 20 caracteres) |
| `firstName` | String | Nombres del docente |
| `lastName` | String | Apellidos del docente |
| `email` | String | Correo electrónico (único, máximo 100 caracteres) |
| `phoneNumber` | String | Teléfono (opcional, máximo 15 caracteres) |
| `department` | String | Área o departamento académico |

## Endpoints
- `/student` : Gestión de estudiantes (GET, POST, PUT, DELETE)
- `/professor` : Gestión de docentes (GET, POST, PUT, DELETE)

> La documentación completa de los endpoints está disponible en **Swagger**. Para acceder, ejecutar el proyecto y abrir:  
> `http://localhost:8089/swagger-ui.html`

## Configuración de la base de datos
- Se utiliza **MySQL**.
- Configuración en `application.properties`:

```properties
spring.application.name=Convocatoria-KevinCalderon
server.port=8089
spring.datasource.url=jdbc:mysql://127.0.0.1/convocatoria
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.generate-ddl=true

¿Cómo ejecutar el proyecto?

1. Clonar el repositorio:

git clone https://github.com/kscv18/Convocatoria-Profundizacion-POO-I.git


2. Abrir el proyecto en Spring Tool Suite o cualquier IDE compatible con Spring Boot.

3. Ejecutar la clase principal ConvocatoriaKevinCalderonApplication.java.

4. Acceder a los servicios REST en:

   - Estudiantes: http://localhost:8089/student
   - Docentes: http://localhost:8089/professor

5. (Opcional) Swagger UI: http://localhost:8089/swagger-ui/index.html

//////Ejemplos JSON para Postman/////////
Estudiantes

Ejemplo 1

{
  "studentCode": "STU001",
  "firstName": "Juan",
  "lastName": "Pérez",
  "birthDate": "2001-05-20",
  "documentNumber": "100100100",
  "major": "Ingeniería de Sistemas",
  "bloodType": "O+",
  "email": "juan.perez@email.com",
  "phoneNumber": "3001234567",
  "semester": 5,
  "enrollmentYear": 2020
}


Ejemplo 2

{
  "studentCode": "STU002",
  "firstName": "María",
  "lastName": "Gómez",
  "birthDate": "2000-08-15",
  "documentNumber": "200200200",
  "major": "Arquitectura",
  "bloodType": "A-",
  "email": "maria.gomez@email.com",
  "phoneNumber": "3009876543",
  "semester": 7,
  "enrollmentYear": 2019
}


Ejemplo 3

{
  "studentCode": "STU003",
  "firstName": "Carlos",
  "lastName": "Ramírez",
  "birthDate": "2002-01-10",
  "documentNumber": "300300300",
  "major": "Administración",
  "bloodType": "B+",
  "email": "carlos.ramirez@email.com",
  "phoneNumber": "3101239876",
  "semester": 3,
  "enrollmentYear": 2021
}


Profesores

Ejemplo 1

{
  "professorCode": "PROF001",
  "documentType": "CC",
  "documentNumber": "111111111",
  "firstName": "Luis",
  "lastName": "Martínez",
  "email": "luis.martinez@email.com",
  "phoneNumber": "3123456789",
  "department": "Ingeniería de Sistemas"
}


Ejemplo 2

{
  "professorCode": "PROF002",
  "documentType": "CC",
  "documentNumber": "222222222",
  "firstName": "Ana",
  "lastName": "Rodríguez",
  "email": "ana.rodriguez@email.com",
  "phoneNumber": "3109876543",
  "department": "Arquitectura"
}


Ejemplo 3

{
  "professorCode": "PROF003",
  "documentType": "CC",
  "documentNumber": "333333333",
  "firstName": "Miguel",
  "lastName": "García",
  "email": "miguel.garcia@email.com",
  "phoneNumber": "3111234567",
  "department": "Administración"
}
