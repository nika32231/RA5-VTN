# Proyecto RA5 - Resumen de actividades

Este README es una guía breve y sencilla que explica qué hace cada actividad dentro de la carpeta `src`.

- `actividad2`:
  - Clases para gestionar la conexión segura y operaciones básicas con la base XML/REST.
  - `ConexionSegura`, `ConexionXMLDB`, `ExistRESTClient`, `GestorColecciones` y un `TestConexionSegura` de ejemplo.
  - Subpaquete `excepciones` con excepciones personalizadas relacionadas con la conexión XMLDB.

- `actividad3`:
  - Gestión de almacenamiento y mantenimiento de documentos XML.
  - Clases: `AlmacenDocumentos`, `BackupRestauracion`, `CargaMasiva`, `CrearEstructura`, `ValidadorXML`.
  - Funcionalidades: validar XML, crear estructura de colecciones y cargar/respaldar documentos.

- `actividad4`:
  - Consultas XQuery/XPath sobre la colección de la biblioteca.
  - `ConsultasBiblioteca` y el subdirectorio `consultas/` con varias consultas `.xq` (FLWOR, XPath, agregaciones, construcción de XML, etc.).

- `actividad5`:
  - Servicio de operaciones sobre libros mediante XQuery/XQuery Update o REST.
  - `LibroService` y `operaciones/` con scripts `.xq` para `INSERT`, `DELETE`, `REPLACE`, y condicionales.

- `actividad6`:
  - Capa de dominio y acceso a datos para la biblioteca.
  - Clases clave: `Libro` (modelo), `LibroDAO` (DAO), `GenericXMLDAO`, `JAXBService`, `ExistRESTClientExtendido`.
  - `Biblioteca` y `BibliotecaApp`: aplicación consola con menú y `main` para ejecutar la app.

- `resources`:
  - `collection-config/collection.xconf` con configuración de colecciones para la base XML.
  - `xsd/libro.xsd` esquema para validar documentos de tipo `Libro`.

- `datos/libros/`:
  - XML de datos de ejemplo: `biblioteca.xml` y `libro_prueba.xml`.

Ejecución rápida (opcional):
1. Compilar con Maven: `mvn package`.
2. Ejecutar la aplicación de consola: `java -cp target\classes actividad6.BibliotecaApp`.

Este README es intencionalmente breve. Para más detalles, abre las clases dentro de cada paquete.

