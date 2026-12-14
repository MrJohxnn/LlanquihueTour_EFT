![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Evaluación Parcial 3 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Johann Bernardo Gómez Norambuena
- **Sección:** 24684441
- **Carrera:** Desarrollo de Aplicaciones
- **Sede:** Online

---

## 📘 Descripción general del sistema

**Llanquihue Tour** es una aplicación desarrollada en Java para representar y administrar información de diferentes entidades de una empresa de turismo mediante programación orientada a objetos.

El proyecto aplica los conceptos de **encapsulamiento, herencia, composición, interfaces y polimorfismo**, utilizando clases relacionadas para organizar y gestionar la información.

La clase abstracta `Persona` contiene los atributos comunes de clientes, empleados, guías turísticos y colaboradores externos. A su vez, utiliza objetos `Direccion` y `Rut` mediante composición.

En esta tercera evaluación, el sistema incorpora la interfaz `Registrable`, que establece un comportamiento común para las entidades mediante el método `mostrarResumen()`.

Las clases `GuiaTuristico` y `ColaboradorExterno` implementan indirectamente esta interfaz mediante la herencia de `Persona`, mientras que la clase `Vehiculo` la implementa directamente.

Mediante una colección polimórfica `ArrayList<Registrable>`, el sistema permite almacenar diferentes tipos de entidades y utilizar `instanceof` para identificar y procesar sus características específicas.

Además, se incorpora una interfaz gráfica desarrollada con Java Swing, permitiendo registrar entidades, consultar sus datos y visualizar un resumen general sin necesidad de utilizar la consola.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 src/
├── app/         # AppLlanquihueTour: clase principal
├── model/       # Entidades e interfaz Registrable
├── utiles/      # Rut: representación y validación del RUT
├── service/     # GestionPersonas: administración de personas
├── data/        # CargarPersonas y GestorEntidades
└── ui/          # MenuPrincipal: interfaz gráfica
```

El proyecto también conserva el archivo `personas.txt` y las funcionalidades desarrolladas durante la Evaluación Parcial 2.

### Clases principales

- **Registrable:** interfaz que establece el método común `mostrarResumen()`.
- **Persona:** clase abstracta que contiene los atributos comunes de las personas e implementa la interfaz `Registrable`.
- **Cliente:** hereda de `Persona` y agrega código de cliente y condición de cliente frecuente.
- **Empleado:** hereda de `Persona` y agrega código de empleado, cargo y sueldo.
- **GuiaTuristico:** hereda de `Persona` e incorpora código de guía, especialidad e idioma.
- **ColaboradorExterno:** hereda de `Persona` e incorpora código de colaborador, servicio y empresa.
- **Vehiculo:** implementa directamente `Registrable` y almacena patente, marca, modelo, tipo de vehículo y capacidad de pasajeros.
- **Direccion:** representa los datos de ubicación asociados a una persona.
- **Rut:** representa el RUT e incorpora su validación mediante el algoritmo Módulo 11.
- **GestionPersonas:** administra una colección `ArrayList<Persona>`, permitiendo agregar, buscar, filtrar y mostrar registros.
- **CargarPersonas:** permite leer el archivo `personas.txt` y construir los objetos correspondientes.
- **GestorEntidades:** administra una colección polimórfica `ArrayList<Registrable>`, permitiendo registrar, listar y generar un resumen de las entidades.
- **MenuPrincipal:** administra la interfaz gráfica, las opciones del menú y las validaciones de los datos ingresados.
- **AppLlanquihueTour:** contiene el método `main` e inicializa la aplicación.

---

## 🖥️ Funcionalidades del sistema

La interfaz gráfica permite acceder a las siguientes opciones:

1. Registrar guía turístico.
2. Registrar colaborador externo.
3. Registrar vehículo.
4. Listar entidades.
5. Resumen de entidades.
6. Salir de la aplicación.

### Registro de entidades

El sistema permite ingresar los datos correspondientes a cada tipo de entidad mediante ventanas de diálogo.

Durante el registro se realizan las siguientes validaciones:

- Campos de texto obligatorios.
- Ingreso de números enteros positivos.
- Validación del RUT mediante el algoritmo Módulo 11.
- Control de excepciones mediante `try-catch`.
- Cancelación del registro en cualquier etapa.

Cuando se detecta un dato incorrecto, el sistema informa el error y permite ingresar nuevamente el dato sin perder la información anterior.

### Listado de entidades

El sistema utiliza el método `mostrarResumen()` de la interfaz `Registrable` para obtener la información de cada entidad almacenada.

El listado se presenta mediante un componente `JTextArea` de solo lectura, incorporando un `JScrollPane` para facilitar la visualización de múltiples registros.

### Resumen de entidades

Mediante el uso de `instanceof`, el sistema identifica los diferentes tipos de objetos almacenados y realiza operaciones específicas:

- **Guías turísticos:** contabiliza los registros y muestra sus especialidades.
- **Colaboradores externos:** contabiliza los registros y muestra los servicios ofrecidos.
- **Vehículos:** contabiliza los registros y calcula la capacidad total de pasajeros.

También se informa la cantidad total de entidades registradas.

---

## ⚙️ Instrucciones para clonar y ejecutar el proyecto

### Requisitos previos

Para compilar y ejecutar el proyecto se necesita:

- **Java Development Kit (JDK):** versión 26 o superior.
- **Entorno de desarrollo:** IntelliJ IDEA.
- **Git:** para clonar el repositorio (opcional si se descarga como ZIP).

El proyecto utiliza Java Swing, por lo que no requiere instalar bibliotecas externas.

### Pasos para ejecutar

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/MrJohxnn/LlanquihueTour_EP3.git
```

2. Abre el proyecto **LlanquihueTour_EP3** en IntelliJ IDEA.
3. Verifica que el proyecto tenga configurado un JDK compatible.
4. Comprueba que la carpeta `src` esté configurada como directorio de código fuente (Sources Root).
5. Ubica la clase `AppLlanquihueTour` dentro del paquete `app`.
6. Ejecuta el método `main` mediante la opción **Run** de IntelliJ IDEA.
7. Utiliza el menú principal para registrar y consultar las entidades.

### Almacenamiento de datos

Las entidades registradas durante la ejecución se almacenan temporalmente en una colección `ArrayList<Registrable>`.

La aplicación comienza sin registros y los datos ingresados se mantienen disponibles mientras el programa se encuentre en ejecución.

**Importante:** al cerrar la aplicación, los registros ingresados durante la sesión se eliminan de la memoria.

### Archivo de datos del EP2

El proyecto conserva el archivo `personas.txt`, utilizado durante la Evaluación Parcial 2 para cargar registros de clientes y empleados.

También se mantienen las clases `CargarPersonas` y `GestionPersonas`, junto con sus funcionalidades de lectura, búsqueda, filtrado y validación de registros.

Sin embargo, estas funcionalidades no se ejecutan automáticamente al iniciar la aplicación del EP3, ya que esta evaluación se centra en el registro de entidades mediante la interfaz gráfica.

---

## 🧪 Pruebas adicionales

El proyecto permite comprobar el funcionamiento de sus principales características mediante diferentes pruebas.

### 1. Consulta sin registros

Al iniciar la aplicación, selecciona las opciones:

- Listar entidades.
- Resumen de entidades.

El listado informa que no existen entidades registradas y el resumen muestra los contadores en cero.

### 2. Registro de un guía turístico

Selecciona la opción **Registrar guía turístico** e ingresa los siguientes datos de ejemplo:

| Campo | Valor |
|---|---|
| Nombre | Pedro |
| Apellido | González |
| RUT | 12345678 |
| Dígito verificador | 5 |
| Calle | Los Alerces |
| Número | 120 |
| Comuna | Puerto Varas |
| Ciudad | Puerto Varas |
| Código guía | G001 |
| Especialidad | Trekking |
| Idioma | Español |

Una vez completado el registro, el sistema informa que el guía turístico fue registrado correctamente.

### 3. Registro de un colaborador externo

Selecciona la opción **Registrar colaborador externo** e ingresa los siguientes datos de ejemplo:

| Campo | Valor |
|---|---|
| Nombre | Daniela |
| Apellido | Muñoz |
| RUT | 11111111 |
| Dígito verificador | 1 |
| Calle | Los Copihues |
| Número | 350 |
| Comuna | Frutillar |
| Ciudad | Frutillar |
| Código colaborador | CE001 |
| Servicio | Gastronomía |
| Empresa | Sabores del Sur |

Una vez completado el registro, el sistema informa que el colaborador externo fue registrado correctamente.

### 4. Registro de vehículos

Selecciona la opción **Registrar vehículo** e ingresa los siguientes datos de ejemplo:

| Campo | Vehículo 1 | Vehículo 2 |
|---|---|---|
| Patente | ABCD12 | EFGH34 |
| Marca | Mercedes-Benz | Hyundai |
| Modelo | Sprinter | H1 |
| Tipo de vehículo | Minibus | Van |
| Capacidad | 15 | 9 |

Registra ambos vehículos para comprobar posteriormente el cálculo de la capacidad total de pasajeros.

### 5. Validación de datos

Para comprobar las validaciones del sistema, se pueden realizar las siguientes pruebas:

- Dejar un campo de texto vacío.
- Ingresar letras en un campo numérico.
- Ingresar números negativos o iguales a cero.
- Ingresar un RUT con un dígito verificador incorrecto.
- Cancelar un registro antes de finalizarlo.

El sistema informa los errores correspondientes y evita incorporar registros incompletos.

### 6. Listado y polimorfismo

Después de registrar las entidades de ejemplo, selecciona la opción **Listar entidades**.

El sistema muestra la información de los diferentes tipos de objetos almacenados en la misma colección `ArrayList<Registrable>`, utilizando el método `mostrarResumen()`.

El listado permite desplazarse mediante una barra de scroll y no permite modificar directamente su contenido.

### 7. Resumen de entidades e instanceof

Selecciona la opción **Resumen de entidades**.

Si se registraron correctamente todas las entidades de ejemplo, el resultado esperado es:

```plaintext
Total de entidades: 4

Guias turisticos: 1
Especialidades:
 - Trekking

Colaboradores externos: 1
Servicios:
 - Gastronomía

Vehiculos: 2
Capacidad total: 24 pasajeros
```

Esta funcionalidad demuestra el uso de `instanceof` y casting para realizar operaciones diferenciadas según el tipo de entidad.

### 8. Cierre de la aplicación

Selecciona la opción **Salir** y vuelve a ejecutar el programa.

Comprueba que la aplicación inicia nuevamente sin registros, debido a que las entidades se almacenan únicamente en memoria.

---

## 📚 Documentación del código

Las clases y métodos del proyecto cuentan con documentación mediante JavaDocs, describiendo sus responsabilidades, parámetros y valores de retorno.

Esta documentación facilita la comprensión de la estructura del sistema y de los conceptos de programación orientada a objetos aplicados durante su desarrollo.

---

**Repositorio GitHub:** [LlanquihueTour_EP3](https://github.com/MrJohxnn/LlanquihueTour_EP3)

**Fecha de entrega:** 13/12/2026

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Evaluación Parcial 3