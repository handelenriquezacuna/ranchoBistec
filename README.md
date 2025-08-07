# Sistema de Gestión de Ganado - Rancho El Buen Bistec

## Descripción
Sistema cliente/servidor desarrollado en Java para la gestión integral del ganado bovino del Rancho "El Buen Bistec". Permite registrar animales, gestionar eventos (vacunaciones, traslados, cuarentenas, etc.) y mantener un historial completo por animal.

## Características Principales

### Arquitectura Cliente/Servidor
- **Servidor concurrente**: Maneja múltiples conexiones simultáneas usando hilos (Threads)
- **Comunicación por Sockets**: Protocolo personalizado para intercambio de datos
- **Patrón MVC**: Separación clara entre Modelo, Vista y Controlador
- **DAO Pattern**: Gestión eficiente de acceso a datos

### Funcionalidades del Sistema
- **Registro de Animales**: Datos completos incluyendo origen (nacido/comprado)
- **Gestión de Eventos**: Vacunaciones, desparasitaciones, pesajes, traslados, cuarentenas
- **Cuarentena Automática**: Se genera automáticamente para animales comprados
- **Historial Completo**: Seguimiento detallado por animal
- **Interfaz Gráfica**: GUI desarrollada en Java Swing

## Requisitos del Sistema

### Software Requerido
- **Java 17**
- **MySQL 8.0**
- **Maven 3.6**

## Instalación y Configuracion

### 1. Clonar/Descargar el Proyecto
```bash
# Si tienes el proyecto en un repositorio
git clone [URL_DEL_REPOSITORIO]
cd ranchoBuenBistec
```

### 2. Configurar Base de Datos

#### Crear la Base de Datos:
```sql
CREATE DATABASE IF NOT EXISTS rancho_ganadero;
USE rancho_ganadero;

CREATE TABLE Animal (
id_animal INT AUTO_INCREMENT PRIMARY KEY,
identificacion VARCHAR(50) UNIQUE NOT NULL,
raza VARCHAR(50) NOT NULL,
sexo VARCHAR(50) NOT NULL,
fecha_nacimiento DATE NOT NULL,
peso_nacimiento DECIMAL(5,2),
nombre VARCHAR(100),
color_pelaje VARCHAR(50),
notas TEXT,
es_comprado BOOLEAN NOT NULL,
fecha_compra DATE,
hato_origen VARCHAR(100),
fotografia 	VARCHAR(100)
);

CREATE TABLE Evento (
id_evento INT AUTO_INCREMENT PRIMARY KEY,
id_animal INT,
tipo_evento VARCHAR(50) NOT NULL,
fecha_evento DATE NOT NULL,
estado VARCHAR(50),
detalles TEXT,
FOREIGN KEY (id_animal) REFERENCES Animal(id_animal)
);
```

#### Configurar Conexion:
Editar `src/main/resources/database.properties` si es necesario:
```properties
db.host=localhost
db.port=3306
db.database=rancho_ganadero
db.username=root
db.password=Root@1234!
```

### 3. Compilar el Proyecto
```bash
mvn clean compile
```

### 4. Ejecutar la Aplicación

#### Opción 1: Ejecutar Servidor y Cliente por Separado

**Terminal 1 - Servidor:**
```bash
mvn exec:java -Dexec.mainClass="Main.Main" -Dexec.args="servidor"
```

**Terminal 2 - Cliente:**
```bash
mvn exec:java -Dexec.mainClass="Main.Main"
```

#### Opción 2: Usar IDE (Recomendado)

1. **Servidor**: Ejecutar `com.rancho.servidor.ServidorRancho.main()`
2. **Cliente**: Ejecutar `com.rancho.vista.VentanaPrincipal.main()`

## Estructura del Proyecto

```
src/main/java/
├── Main/
│   └── Main.java                    # Punto de entrada principal
├── com/rancho/
│   ├── modelo/                      # Clases del modelo
│   │   ├── Animal.java
│   │   ├── Evento.java
│   │   ├── TipoEvento.java (enum)
│   │   └── Mensaje.java
│   ├── dao/                         # Acceso a datos
│   │   ├── AnimalDAO.java
│   │   └── EventoDAO.java
│   ├── util/                        # Utilidades
│   │   └── DatabaseConnection.java
│   ├── servidor/                    # Servidor
│   │   └── ServidorRancho.java
│   ├── cliente/                     # Cliente
│   │   └── ClienteRancho.java
│   ├── controlador/                 # Controladores
│   │   └── ControladorServidor.java
│   └── vista/                       # Interfaces gráficas
│       ├── VentanaPrincipal.java
│       ├── VentanaRegistroAnimal.java
│       ├── VentanaBuscarAnimal.java
│       ├── VentanaListarAnimales.java
│       ├── VentanaRegistroEvento.java
│       └── VentanaHistorialEventos.java
└── resources/
    └── database.properties          # Configuración DB
```

## Uso del Sistema

### 1. Iniciar el Servidor
El servidor debe iniciarse primero y mostrará:
```
=== SERVIDOR RANCHO EL BUEN BISTEC ===
Servidor iniciado en puerto 12345
Esperando conexiones de clientes...
```

### 2. Conectar Cliente
1. Ejecutar la aplicación cliente
2. Hacer clic en "Conectar"
3. Una vez conectado, se habilitan todas las funcionalidades

### 3. Funcionalidades Disponibles

#### Registrar Animal
- Completar formulario con datos del animal
- Seleccionar si es nacido en rancho o comprado
- Si es comprado, se genera automáticamente un evento de cuarentena

#### Buscar Animal
- Buscar por ID o identificación
- Ver información completa del animal y su historial

#### Listar Animales
- Ver tabla con todos los animales registrados
- Funcionalidad de ver detalles individuales

#### Registrar Evento
- Seleccionar animal de la lista
- Elegir tipo de evento (vacunación, pesaje, etc.)
- Agregar detalles específicos

#### Historial de Eventos
- Ver todos los eventos o filtrar por animal
- Información detallada de cada evento

## Tipos de Eventos Soportados

1. **VACUNACION**: Registro de vacunas aplicadas
2. **DESPARASITACION**: Tratamientos antiparasitarios
3. **PESAJE**: Control de peso del animal
4. **TRASLADO_LOTE**: Movimientos entre lotes
5. **CUARENTENA**: Aislamiento temporal (automático para comprados)

## Datos de Prueba

El archivo `datos_prueba.sql` incluye:
- 10 animales de diferentes razas
- Eventos asociados a cada animal
- Ejemplos de animales nacidos y comprados
- Eventos de cuarentena automáticos

## Solución de Problemas Comunes

### Error de Conexión al Servidor
- Verificar que el servidor esté ejecutándose
- Confirmar que el puerto 12345 esté disponible

### Error de Base de Datos
- Verificar que MySQL esté ejecutándose
- Confirmar credenciales en `database.properties`
- Verificar que la base de datos `rancho_ganadero` exista

### Problemas de Compilación
- Verificar versión de Java (mínimo 17)
- Ejecutar `mvn clean compile` para limpiar y recompilar

## Arquitectura Técnica

### Comunicación Cliente-Servidor
- Protocolo personalizado usando objetos `Mensaje`
- Serialización de objetos Java
- Manejo de múltiples conexiones concurrentes

### Validaciones Implementadas
- Validación de campos obligatorios
- Formato de fechas (dd/MM/yyyy)
- Validación de tipos de datos numéricos
- Prevención de datos duplicados

### Manejo de Excepciones
- Try-catch en todas las operaciones críticas
- Mensajes de error informativos para el usuario
- Log de errores en consola del servidor
