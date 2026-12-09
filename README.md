<h1 align="center">Sistema de Agencia de Viajes</h1>

<p align="center">
  Gestión de pasajeros, aeropuertos y vuelos en Java, con estructuras de datos propias.
</p>

## Funcionalidades

**Pasajeros**
- Registro con validación de cédula
- Búsqueda, listados ordenados y filtrado por categoría

**Aeropuertos y vuelos**
- Registro y consulta
- Ciclo de vida del vuelo: programado, abierto, cerrado y finalizado

**Reservas y embarque**
- Reservas con sobreventa del 10 % sobre la capacidad
- Check-in según la capacidad real del vuelo
- Embarque y despegue por orden de llegada
- Consulta de asientos contiguos disponibles por clase

## Diseño

- Listas enlazadas y colas implementadas desde cero, sin `ArrayList` ni `HashMap`
- Estructuras elegidas para cumplir la eficiencia exigida en cada operación
- Interfaz `Sistema` provista por la cátedra, implementada en `ImplementacionSistema`
- 16 clases de pruebas con JUnit, una por cada grupo de operaciones

## Tecnologías

<kbd>Java</kbd> <kbd>JUnit</kbd> <kbd>Ant</kbd> <kbd>NetBeans</kbd>

## Ejecución local

1. Clonar el repositorio.
2. Abrir el proyecto en NetBeans.
3. Ejecutar las pruebas de la carpeta `test`.

## Sobre el proyecto

Proyecto académico de la materia Algoritmos y Estructuras de Datos, Universidad ORT Uruguay.