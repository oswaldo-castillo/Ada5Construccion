# Ada5Construccion

Proyecto académico de Construcción de Software enfocado en la revisión, corrección y documentación de una clase heredada para la gestión de inventario.

## Tecnologías utilizadas

- Java 17
- Apache Maven
- JUnit 5
- Javadoc

## Estructura del proyecto

```text
Ada5Construccion/
├── docs/
│   ├── index.html
│   └── GestorInventario.html
├── src/
│   ├── main/
│   │   └── java/
│   │       └── GestorInventario.java
│   └── test/
│       └── java/
│           └── GestorInventarioTest.java
├── pom.xml
├── .gitignore
└── README.md
```

## Pruebas unitarias

Se implementaron cuatro métodos de prueba utilizando JUnit 5 y la estructura AAA (Arrange, Act, Assert).

Las pruebas verifican:

- Cálculo de precios con descuentos válidos e inválidos.
- Disponibilidad de existencias, incluyendo el caso donde el stock es igual a la cantidad solicitada.
- Generación de códigos de lote con categorías válidas, nulas o vacías.
- Rechazo de números de lote iguales a cero o negativos.

Para ejecutar las pruebas desde la raíz del proyecto:

```bash
mvn clean test
```

## Correcciones realizadas

Se identificaron y corrigieron defectos en la lógica original de `GestorInventario.java`:

- Validación de porcentajes de descuento entre 0 y 100.
- Corrección de la comparación de existencias para aceptar el stock exacto.
- Validación de números de lote positivos.

## Documentación Javadoc

Se documentó la clase `GestorInventario` y sus métodos públicos mediante comentarios Javadoc.

La documentación HTML generada se encuentra en la carpeta `docs/`.

Para generarla nuevamente:

```bash
javadoc -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -d docs -author -version src/main/java/GestorInventario.java
```

Abrir `docs/index.html` para consultar la documentación generada.

