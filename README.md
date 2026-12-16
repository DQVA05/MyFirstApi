# MyFirstApi

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0-6DB33F?logo=springboot&logoColor=white)

Mi primera API REST con **Spring Boot**. Es un proyecto de aprendizaje para entender cómo funcionan los controladores REST, las anotaciones de Spring (`@RestController`, `@GetMapping`, `@PostMapping`, `@RequestBody`) y cómo probar endpoints con Postman.

## Endpoints

| Método | Ruta | Cuerpo | Respuesta |
|--------|------|--------|-----------|
| `GET` | `/hello` | — | `Hello, World to my First API!` |
| `POST` | `/sayHello` | texto plano, p. ej. `Ana` | `Hello, Ana` |
| `GET` | `/actuator/health` | — | Estado de la aplicación |

## Cómo ejecutarlo

Requisitos: JDK 21 o superior (Maven no hace falta, el proyecto trae Maven Wrapper).

```bash
git clone https://github.com/DQVA05/MyFirstApi.git
cd MyFirstApi
./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run
```

La API queda en <http://localhost:8080>.

### Probar con curl

```bash
curl http://localhost:8080/hello
curl -X POST -H "Content-Type: text/plain" -d "Ana" http://localhost:8080/sayHello
```

### Probar con Postman

1. Crea una petición `POST` a `http://localhost:8080/sayHello`.
2. En **Body** elige **raw** → **Text** y escribe un nombre.
3. Pulsa **Send**.

## Pruebas

```bash
./mvnw test
```

Las pruebas usan `MockMvc` para llamar a los dos endpoints sin levantar un servidor real.

## Lo que aprendí

- Qué hace cada anotación de Spring Web (están explicadas en los comentarios de `DemoApplication.java`).
- La diferencia entre peticiones `GET` y `POST` y cómo leer el cuerpo de una petición.
- Cómo verificar método, URL y cabeceras cuando una petición falla.

## Autor

[DQVA05](https://github.com/DQVA05)
