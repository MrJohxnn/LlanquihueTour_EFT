![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# Evaluación Final Transversal – Desarrollo Orientado a Objetos I

<img src="src/recursos/logo_llanquihue.png" alt="Logo Llanquihue Tour" width="180">

## Autor del proyecto

- **Nombre completo:** Johann Bernardo Gómez Norambuena
- **Sección:** 24684441
- **Carrera:** Desarrollo de Aplicaciones
- **Sede:** Online
- **Fecha:** 19 de diciembre de 2026
- **Versión:** 4.0 – EFT

## Descripción general

**Llanquihue Tour** es un prototipo de gestión turística desarrollado en Java y Java Swing. Su objetivo es organizar los registros de clientes, guías turísticos, colaboradores externos (proveedores de servicios), vehículos, paquetes turísticos, itinerarios y reservas de una agencia de turismo.

El sistema reutiliza y amplía el trabajo de las evaluaciones anteriores, integrando los principios de programación orientada a objetos (POO), colecciones, búsqueda, validación de datos y una interfaz gráfica con identidad visual institucional.

## Funcionalidades

| Módulo | Funcionalidad |
| --- | --- |
| Clientes | Registrar clientes con RUT, código, dirección y condición de cliente frecuente. |
| Guías turísticos | Registrar guías, especialidad e idioma. |
| Colaboradores externos | Registrar proveedores de servicios y sus respectivas empresas. |
| Vehículos | Registrar patente, marca, modelo, tipo y capacidad de pasajeros. |
| Paquetes turísticos | Registrar código, nombre, precio por pasajero y capacidad; consultar cupos reservados y disponibles. |
| Itinerarios | Agregar actividades, indicar horas de inicio y término, asignar guías y visualizar la programación mediante una línea de tiempo gráfica. |
| Reservas | Seleccionar cliente y paquete, indicar pasajeros, calcular el precio total, descontar cupos y cancelar reservas conservando su historial durante la sesión. |

La interfaz utiliza pestañas, tablas no editables, buscadores, indicadores de registros, formularios modales y mensajes de validación. Los precios se presentan en pesos chilenos.

### Validaciones

- RUT mediante el algoritmo de módulo 11; rechazo de RUT inválidos o duplicados.
- Códigos de personas únicos dentro de cada categoría y códigos de paquetes y reservas únicos.
- Patentes no repetidas y capacidades mayores que cero.
- Precios y cupos de los paquetes mayores que cero.
- Campos obligatorios en los formularios.
- Horas en formato HH:mm con máscara de ingreso y validación de horas reales.
- Hora de término posterior a la hora de inicio; rechazo de actividades con horarios superpuestos en el mismo paquete.
- Prevención de reservas duplicadas y de sobreventa de cupos.
- Liberación de cupos al cancelar una reserva; rechazo de una segunda cancelación.

## Estructura del proyecto

```text
LlanquihueTour_EFT/
├── personas.txt
├── README.md
└── src/
    ├── app/
    │   └── AppLlanquihueTour.java
    ├── data/
    │   ├── CargarPersonas.java
    │   └── GestorEntidades.java
    ├── excepciones/
    │   └── RutInvalidoException.java
    ├── model/
    │   ├── Persona.java
    │   ├── Cliente.java
    │   ├── GuiaTuristico.java
    │   ├── ColaboradorExterno.java
    │   ├── Direccion.java
    │   ├── Registrable.java
    │   ├── Vehiculo.java
    │   ├── Itinerario.java
    │   ├── PaqueteTuristico.java
    │   └── Reserva.java
    ├── service/
    │   └── GestionTuristica.java
    ├── ui/
    │   ├── VentanaPrincipal.java
    │   ├── FormularioRegistro.java
    │   ├── FormularioTuristico.java
    │   ├── Dialogos.java
    │   └── PanelItinerario.java
    ├── utiles/
    │   ├── Rut.java
    │   └── Estilos.java
    └── recursos/
        └── logo_llanquihue.png
```

## Clases principales y responsabilidades

| Clase | Responsabilidad |
| --- | --- |
| AppLlanquihueTour | Inicializa los gestores, carga el TXT y abre la interfaz gráfica. |
| Persona | Clase abstracta con nombre, apellido, dirección y RUT comunes a las personas. |
| Cliente | Especializa Persona con código y condición de cliente frecuente. |
| GuiaTuristico | Especializa Persona con código, especialidad e idioma. |
| ColaboradorExterno | Especializa Persona con código, servicio y empresa. |
| Direccion | Encapsula calle, número, comuna y ciudad. |
| Rut | Representa y valida el RUT mediante el cálculo del dígito verificador. |
| Registrable | Define el método común mostrarResumen(). |
| Vehiculo | Implementa Registrable y representa un vehículo y su capacidad. |
| Itinerario | Representa una actividad con horario y guía responsable. |
| PaqueteTuristico | Agrupa actividades y administra precio y disponibilidad de cupos. |
| Reserva | Relaciona cliente y paquete; administra pasajeros, total, fecha y estado. |
| GestorEntidades | Administra la colección polimórfica de entidades, validaciones, búsquedas y filtros. |
| CargarPersonas | Lee personas.txt en UTF-8 y convierte los registros en objetos. |
| GestionTuristica | Administra las colecciones de paquetes y reservas. |
| RutInvalidoException | Excepción personalizada de validación del RUT. |
| VentanaPrincipal | Presenta tablas, pestañas, buscadores, acciones e indicadores. |
| FormularioRegistro | Gestiona el ingreso de personas y vehículos. |
| FormularioTuristico | Gestiona formularios de paquetes, actividades y reservas. |
| Dialogos | Centraliza el diseño de ventanas emergentes y mensajes. |
| PanelItinerario | Dibuja la línea de tiempo de las actividades con barras proporcionales. |
| Estilos | Centraliza la paleta de colores y las fuentes. |

## Aplicación de los principios de POO

- **Encapsulamiento:** atributos privados y acceso mediante constructores, getters, setters y métodos de negocio. Los cupos reservados se modifican mediante métodos específicos.
- **Abstracción y herencia:** Persona es una clase abstracta de la que heredan Cliente, GuiaTuristico y ColaboradorExterno.
- **Interfaces:** Persona y Vehiculo implementan Registrable; las subclases de Persona heredan ese contrato.
- **Polimorfismo:** GestorEntidades administra un ArrayList de Registrable y usa mostrarResumen() para obtener la información de distintos tipos de objetos.
- **Composición y asociación:** Persona contiene objetos Direccion y Rut. PaqueteTuristico reúne objetos Itinerario, cada uno asociado a un GuiaTuristico. Reserva relaciona Cliente y PaqueteTuristico.
- **Sobreescritura:** las entidades redefinen toString() y, donde corresponde, mostrarResumen() mediante @Override.
- **Sobrecarga:** GestorEntidades dispone de buscarPorRut(String) y buscarPorRut(int, char).
- **Colecciones:** ArrayList permite registrar, recorrer, buscar y filtrar entidades, paquetes, itinerarios y reservas.
- **Excepciones:** RutInvalidoException comunica errores de RUT; IllegalArgumentException controla reglas de negocio y los formularios capturan errores para informar al usuario.

## Datos externos

El archivo `personas.txt` se encuentra en la raíz del proyecto. Contiene seis registros de prueba: tres clientes, dos guías turísticos y un colaborador externo.

Los campos están separados por punto y coma. La estructura común es:

```text
TIPO;nombre;apellido;numeroRut;dv;calle;numero;comuna;ciudad;codigo;datosEspecificos
```

- CLIENTE: cliente frecuente (true/false).
- GUIA: especialidad e idioma.
- COLABORADOR: servicio y empresa.

La carga se ejecuta al iniciar el programa. La consola informa los registros cargados y rechazados; las personas ingresadas desde el TXT pasan por el gestor de entidades.

**Alcance del prototipo:** los cambios realizados durante la ejecución se conservan en memoria. Al reiniciar la aplicación se recargan los datos iniciales del TXT; no se sobrescribe ese archivo ni existe una base de datos. Los paquetes contemplan itinerarios dentro de un mismo día y una disponibilidad general de cupos.

## Requisitos e instrucciones de ejecución

- JDK 21 o superior (compilación y pruebas verificadas con Java 21).
- IntelliJ IDEA.
- Git, opcional si se descarga el ZIP.
- No requiere dependencias externas.

### Clonar el repositorio

```bash
git clone https://github.com/MrJohxnn/LlanquihueTour_EFT.git
cd LlanquihueTour_EFT
```

### Ejecutar desde IntelliJ IDEA

1. Abrir la carpeta LlanquihueTour_EFT mediante File → Open.
2. En File → Project Structure, configurar un JDK compatible.
3. Si IntelliJ no identifica el código fuente, hacer clic derecho en src → Mark Directory as → Sources Root.
4. Abrir `src/app/AppLlanquihueTour.java` y ejecutar el método main.
5. Si se necesita ajustar el directorio de trabajo, seleccionar la raíz LlanquihueTour_EFT en Run → Edit Configurations. Esto permite localizar personas.txt y el recurso gráfico.
6. Comprobar que la consola muestre seis registros cargados, sin registros rechazados.

### Ejecutar desde PowerShell (alternativa)

Desde la carpeta raíz y con el JDK configurado en PATH:

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
$fuentes = (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
javac -encoding UTF-8 -d out $fuentes
java -cp "out;src" app.AppLlanquihueTour
```

## Ejemplo de uso para la demostración

1. Consultar los clientes y guías que se cargaron desde el TXT.
2. En Paquetes turísticos, registrar PT001, Ruta del Lago Llanquihue, precio 35000 y 15 cupos.
3. Seleccionar PT001 y agregar las actividades de ejemplo: 09:00–10:30, 11:00–13:00 y 14:00–16:00, con los guías registrados.
4. Visualizar el itinerario gráfico y comprobar que un horario superpuesto es rechazado.
5. En Reservas, registrar R001 para un cliente, PT001 y cuatro pasajeros. El total es $140.000 y los cupos disponibles disminuyen a 11.
6. Cancelar R001 y comprobar que se restauran los 15 cupos y se conserva la reserva con estado Cancelada.
7. Intentar ingresar un RUT o código duplicado y comprobar que se muestra el mensaje de validación.

## Documentación del código

Las clases y sus métodos principales se documentan mediante JavaDocs. Es posible generar la documentación HTML desde PowerShell, en la raíz del proyecto:

```powershell
$fuentes = (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
javadoc -encoding UTF-8 -charset UTF-8 -d docs $fuentes
```

A continuación, abrir docs/index.html en el navegador. No es necesario compilar la documentación para ejecutar el programa.

## Uso de herramientas de apoyo

Durante el desarrollo utilicé ChatGPT como apoyo para la programación, resolución de errores, renovación de la interfaz gráfica y documentación. Realicé pruebas de funcionamiento y ajustes en IntelliJ IDEA para verificar la aplicación y sus validaciones.

---

**Repositorio GitHub:** [LlanquihueTour_EFT](https://github.com/MrJohxnn/LlanquihueTour_EFT)
