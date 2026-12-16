# 🌱 EcoGuide

Aplicación de escritorio educativa para aprender sobre sostenibilidad, reciclaje y los Objetivos de Desarrollo Sostenible (ODS). EcoGuide combina un recorrido de registro por varias ventanas con secciones informativas y recursos ambientales.

Desarrollado como proyecto académico, permite explorar conceptos de Java, interfaces gráficas, validación de datos, persistencia local y pruebas unitarias.

## ✨ Funcionalidades

- 📝 Registro guiado en varias ventanas para capturar datos personales, de contacto y credenciales.
- 📋 Resumen final para revisar la información ingresada antes de registrar la cuenta.
- 🔐 Inicio de sesión y almacenamiento de cuentas mediante SQLite.
- 🌍 Contenido educativo sobre los ODS, reciclaje, consejos, noticias y videos.
- 🗺️ Sección de mapas con una clasificación demostrativa de ciudades colombianas según su estado de contaminación.
- 🔔 Notificaciones dentro de la aplicación mediante un patrón de sujeto y observadores.
- ✅ Pruebas unitarias con JUnit para clases de datos, validaciones y algunos componentes de la aplicación.

## 🔄 Recorrido de la aplicación

El punto de entrada es `Jframe.Start`. Desde allí se abre el inicio de sesión. Quienes todavía no tienen cuenta pueden comenzar el registro; quienes ya tienen una pueden acceder al contenido.

El registro está dividido en cuatro pantallas consecutivas:

1. **`datosUsuario`** recoge nombre, apellidos, identificación, fecha de nacimiento, género y edad.
2. **`dContacto`** solicita teléfono y correo electrónico.
3. **`Formulario`** solicita nombre de usuario y contraseña.
4. **`registro`** reúne los datos anteriores en un resumen para revisarlos y confirmar el registro.

La clase `Datos` mantiene los valores compartidos en memoria mientras se avanza o se vuelve entre las ventanas, de modo que la información no se pierde durante el formulario. Al confirmar, el flujo inserta los datos de la cuenta en SQLite. El estado compartido entre ventanas no es persistencia permanente por sí solo: la conservación entre ejecuciones depende de la base de datos local.

## 🖥️ Ventanas e interfaces

Las interfaces están implementadas principalmente como clases `JFrame` de Swing. Sus archivos `.form` contienen el diseño visual de NetBeans.

| Interfaz | Propósito |
| --- | --- |
| `Start` | Pantalla inicial y acceso al inicio de sesión. |
| `Login` | Inicio de sesión, acceso al registro y recuperación de contraseña. |
| `datosUsuario` | Primera etapa del registro: información personal. |
| `dContacto` | Segunda etapa: teléfono y correo. |
| `Formulario` | Tercera etapa: credenciales de acceso. |
| `registro` | Resumen final, comprobación de duplicados y confirmación de cuenta. |
| `ReContraseña` | Formulario de recuperación de contraseña por correo. |
| `Bienvenida` | Mensaje de bienvenida tras ingresar. |
| `Menu` | Navegación a las secciones principales. |
| `Informacion` | Acceso al contenido introductorio sobre los ODS. |
| `ODSinfo` | Información general sobre qué son los ODS. |
| `TiposODS` | Listado de los 17 Objetivos de Desarrollo Sostenible. |
| `Reciclaje` | Consejos y accesos a contenidos relacionados con reciclaje. |
| `Consejos` | Sección de consejos ambientales. |
| `Mapas` | Consulta demostrativa del estado de contaminación por ciudad. |
| `Noticias` | Lectura de noticias y temas ambientales. |
| `Videos` | Acceso a recursos audiovisuales. |
| `Notificaciones` | Publicación de noticias y avisos para las ventanas suscritas. |

`Datos` y `Registros` modelan información del usuario; `Validaciones` centraliza comprobaciones de campos; `NotificacionSujeto` y `ObservadorNotificacion` implementan las notificaciones a las interfaces suscritas.

## 🧰 Tecnologías

- **Java 21**
- **Java Swing (`JFrame`)** para las ventanas de escritorio.
- **NetBeans y Apache Ant** para el proyecto y sus formularios visuales.
- **SQLite mediante JDBC** para guardar y consultar cuentas.
- **JUnit** para pruebas unitarias.

## 📁 Estructura del repositorio

```text
.
├── CRC.pdf
├── Pruebas realizadas.pdf
├── Requerimientos.pdf
└── Ventanas/
    └── Ventanas/
        ├── src/Jframe/       # Ventanas, modelos y lógica
        ├── src/imagenes/     # Recursos gráficos
        ├── test/Jframe/      # Pruebas unitarias
        └── nbproject/        # Configuración del proyecto NetBeans
```

### 📄 Documentos incluidos

- [`Requerimientos.pdf`](Requerimientos.pdf): documento de requerimientos del proyecto.
- [`CRC.pdf`](CRC.pdf): documento de diseño CRC incluido con el proyecto.
- [`Pruebas realizadas.pdf`](Pruebas%20realizadas.pdf): documentación de las pruebas realizadas.

## ▶️ Ejecución y configuración

Abre `Ventanas/Ventanas` como proyecto Java con Ant en NetBeans y ejecuta la clase principal `Jframe.Start`. El proyecto contiene referencias a dependencias y rutas locales heredadas del entorno de desarrollo original; puede ser necesario ajustar esas referencias para el equipo actual.

La conexión SQLite está configurada actualmente con una ruta absoluta de Windows en `Login.java` y `registro.java`. Para ejecutar el registro en otro equipo, configura una ruta local válida y asegúrate de contar con el controlador JDBC y la estructura de base de datos esperada por la aplicación.

## 🧪 Pruebas

Las pruebas JUnit se encuentran en `Ventanas/Ventanas/test/Jframe/`. Incluyen casos para `Datos`, `Registros` y `Validaciones`, además de pruebas relacionadas con `Mapas`, `FondoPanel` y el registro. El proyecto también incluye el informe [`Pruebas realizadas.pdf`](Pruebas%20realizadas.pdf).

## 🚀 Alcance y mejoras futuras

EcoGuide es un prototipo educativo, no un sistema ambiental conectado a fuentes de datos en tiempo real. Entre las mejoras que se podrían desarrollar están:

- 🎨 Rediseñar y adaptar las imágenes y componentes para que la interfaz conserve legibilidad y proporciones en pantallas grandes.
- 🌫️ Sustituir la clasificación fija de contaminación por un sistema ambiental real, con fuentes de datos verificables y actualizadas.
- 🔒 Guardar las contraseñas con algoritmos de hash seguros y revisar el manejo de credenciales antes de un uso real.
- 🗄️ Centralizar la configuración de SQLite y mejorar la gestión de errores y la portabilidad de la base de datos.
- 🧪 Ampliar las pruebas automatizadas para cubrir los flujos completos de registro, autenticación y navegación.

---

🎓 Proyecto académico sobre tecnología y educación ambiental.