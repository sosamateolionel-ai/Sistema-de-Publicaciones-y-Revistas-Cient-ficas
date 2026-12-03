# Sistema de Gestión de Publicaciones Académicas

## Descripción

Este proyecto consiste en un sistema desarrollado en Java que permite administrar y clasificar diferentes tipos de publicaciones académicas, validar sus condiciones de indexación y generar referencias bibliográficas utilizando los formatos APA e IEEE.

Mediante programación orientada a objetos, se implementa una clase principal `PublicacionAcademica` y tres clases derivadas: `ArticuloIndexado`, `ActaCongreso` y `TesisDoctoral`.

El programa crea un catálogo de publicaciones, muestra sus fichas bibliográficas, verifica cuáles cumplen los requisitos de indexación y genera sus respectivas citas.

## Funcionamiento del programa

El sistema realiza las siguientes operaciones:

1. Crea un catálogo con cuatro publicaciones académicas.
2. Almacena los títulos, fechas, autores y cantidad de páginas.
3. Identifica el tipo de publicación mediante sobrescritura de métodos.
4. Comprueba los requisitos de indexación según cada categoría.
5. Genera citas bibliográficas en formato APA o IEEE.
6. Muestra una ficha detallada de cada publicación.
7. Reúne todas las referencias bibliográficas.
8. Cuenta cuántas publicaciones cumplen los requisitos de indexación.

## Clases principales

### 1. PublicacionAcademica.java

Es la clase base del sistema y contiene los atributos comunes a todas las publicaciones:

- `titulo`: título de la publicación.
- `fechaPublicacion`: fecha de publicación.
- `autores`: lista de autores.
- `numeroPaginas`: cantidad de páginas.

Entre sus principales métodos se encuentran:

- `getAnio()`: obtiene el año de publicación.
- `getTipo()`: devuelve el tipo genérico de publicación.
- `getFormatoCita()`: establece el formato de cita genérico.
- `validarIndexacion()`: devuelve `false` para una publicación genérica.
- `tieneMetadatosCompletos()`: verifica que existan los metadatos mínimos.
- `generarCita()`: genera una referencia bibliográfica genérica.
- `formatearAutoresApa()`: adapta los nombres de los autores al formato APA.
- `formatearAutoresIeee()`: adapta los nombres al formato IEEE.
- `mostrarFicha()`: presenta los datos principales de la publicación.

También utiliza `LocalDate` para trabajar con fechas y `ArrayList` para almacenar los autores.

### 2. ArticuloIndexado.java

Hereda de `PublicacionAcademica` y representa artículos publicados en revistas académicas.

Agrega los siguientes atributos:

- `revista`: nombre de la revista científica.
- `volumen`: volumen y número de la publicación.
- `factorImpacto`: indicador de impacto académico.
- `cuartil`: clasificación de la revista entre Q1 y Q4.

Para validar su indexación, comprueba que:

- Los metadatos estén completos.
- El factor de impacto sea mayor que cero.
- El cuartil corresponda a un valor entre Q1 y Q4.

Genera las referencias bibliográficas utilizando el formato APA.

### 3. ActaCongreso.java

Hereda de `PublicacionAcademica` y representa trabajos presentados en congresos o simposios.

Agrega los atributos:

- `nombreSimposio`: nombre del evento académico.
- `ciudadSede`: ciudad donde se realizó el evento.

Para validar su indexación, exige que los metadatos estén completos y que el trabajo tenga al menos cuatro páginas.

Genera las referencias bibliográficas utilizando el formato IEEE.

### 4. TesisDoctoral.java

Hereda de `PublicacionAcademica` y representa tesis doctorales.

Agrega los atributos:

- `director`: responsable de la dirección académica.
- `universidad`: institución otorgante.

Para validar su indexación, comprueba que los metadatos estén completos y que tanto el director como la universidad tengan información.

Genera las referencias bibliográficas utilizando el formato APA.

### 5. Main.java

Contiene el método principal y ejecuta la simulación.

Crea un catálogo con cuatro publicaciones:

- Artículo indexado de Laura Gómez y Carlos Pérez.
- Acta de congreso de Marta Díaz, Elena Ruiz y Julián Torres.
- Tesis doctoral de Ricardo Sosa.
- Acta de congreso correspondiente a un resumen preliminar de tres páginas.

Luego recorre el catálogo mediante un arreglo de tipo `PublicacionAcademica`, mostrando las fichas, generando las citas y contando las publicaciones indexables.

## Resultados esperados

El programa obtiene los siguientes resultados:

| Publicación | Tipo | Formato | Indexable |
|---|---|---|---|
| Optimización de redes neuronales en sistemas embebidos | Artículo indexado | APA | Sí |
| Modelos de predicción de demanda energética | Acta de congreso | IEEE | Sí |
| Aprendizaje automático aplicado al diagnóstico por imágenes | Tesis doctoral | APA | Sí |
| Resumen preliminar de resultados | Acta de congreso | IEEE | No |

<text>Cantidad de publicaciones indexables: **3 de 4**.</text>

## Conceptos de programación aplicados

- **Herencia:** las clases `ArticuloIndexado`, `ActaCongreso` y `TesisDoctoral` heredan de `PublicacionAcademica`.
- **Encapsulamiento:** utilización de atributos protegidos y privados, junto con métodos de acceso.
- **Polimorfismo:** almacenamiento de diferentes tipos de publicaciones en un arreglo de tipo `PublicacionAcademica`.
- **Sobrescritura de métodos:** cada subclase implementa sus propias versiones de `getTipo()`, `getFormatoCita()`, `validarIndexacion()`, `generarCita()` y `mostrarFicha()`.
- **Abstracción:** centralización de los atributos y comportamientos comunes en la clase principal.
- **Colecciones:** utilización de `List` y `ArrayList` para almacenar autores.
- **Manejo de fechas:** utilización de `LocalDate` y `DateTimeFormatter`.
- **Formateo de cadenas:** generación de citas bibliográficas con diferentes estructuras.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- API de fechas: `java.time`.
- Colecciones: `java.util.ArrayList` y `java.util.List`.

## Ejecución del proyecto

<img width="1300" height="738" alt="image" src="https://github.com/user-attachments/assets/bb47e78b-f0a1-4836-92a1-2c54061d7f7f" />
<img width="1241" height="159" alt="image" src="https://github.com/user-attachments/assets/0c6cc42b-c88b-4fc9-8a23-fafedbe976ce" />

## Estructura del proyecto

```text
SistemaPublicacionesAcademicas/
├── src/
│   ├── PublicacionAcademica.java
│   ├── ArticuloIndexado.java
│   ├── ActaCongreso.java
│   ├── TesisDoctoral.java
│   └── Main.java
└── README.md
```

## Objetivo del ejercicio

Aplicar los conceptos de programación orientada a objetos mediante un sistema de gestión de publicaciones académicas, utilizando herencia, polimorfismo, encapsulamiento y sobrescritura de métodos.

Además, practicar el manejo de colecciones, fechas y generación automática de referencias bibliográficas en los formatos APA e IEEE.

## Autor

Proyecto académico desarrollado como práctica de programación en Java.
