✈️ AED-ORT-2026 - Sistema de Gestión de Agencia de Viajes

Proyecto académico desarrollado para la materia **Algoritmos y Estructuras de Datos** (ORT Uruguay, Marzo 2026). El sistema resuelve las operaciones de alta demanda de una agencia de viajes, cumpliendo cotas de eficiencia estrictas para cada operación: registro y consulta de pasajeros, aeropuertos, vuelos y reservas.

## 📌 Descripción general

El sistema simula el funcionamiento interno de una agencia de viajes, cubriendo el ciclo de vida completo de un vuelo (Programado → Abierto → Cerrado → Finalizado) y la gestión de pasajeros, reservas, check-in, overbooking y embarque.

El desarrollo fue guiado por una interfaz (`Sistema`) provista por la cátedra, sin modificaciones permitidas, sobre la cual se implementó toda la lógica en `ImplementacionSistema`. El foco principal estuvo puesto en la **selección de estructuras de datos adecuadas** para cumplir órdenes de eficiencia específicos por operación (O(1), O(n), O(k)), sin utilizar clases prearmadas de Java como `ArrayList` o `HashMap`.

## ✅ Estado del proyecto

Las 16 operaciones especificadas en la letra (inicialización, pasajeros, aeropuertos, vuelos, reservas, check-in, embarque y consulta de disponibilidad) están **implementadas y probadas** mediante pruebas unitarias con JUnit.

## ✨ Funcionalidades

- **Pasajeros**: registro con validación de cédula por expresiones regulares, búsqueda, listados ordenados (ascendente/descendente por cédula) y filtrado por categoría (Platino, Frecuente, Estándar, Esporádico).
- **Aeropuertos**: registro y consulta en O(1)/O(n), con cola de vuelos esperando despegue respetando el orden de llegada.
- **Vuelos**: registro, consulta de información, y manejo de su máquina de estados (Programado, Abierto, Cerrado, Finalizado).
- **Reservas y check-in**: reservas con soporte de overbooking (10% configurable sobre la capacidad), check-in respetando la capacidad real del vuelo.
- **Embarque y despegue**: gestión de la cola de vuelos cerrados por aeropuerto, procesados por orden de llegada (FIFO).
- **Disponibilidad de asientos**: consulta de butacas contiguas disponibles por clase (Primera, Ejecutiva, Turista) sobre una matriz de ocupación.

Todas las operaciones devuelven una instancia de la clase `Retorno`, que encapsula el resultado (`OK`, distintos `ERROR_n`, o `NO_IMPLEMENTADA`) junto con un valor entero y/o String según corresponda.

## 🧩 Estructura del proyecto

```
src/
└── sistemaViajes/        → Interfaz Sistema, ImplementacionSistema y estructuras de datos propias
test/
└── sistemaViajes/        → Pruebas unitarias (JUnit)
nbproject/                → Configuración del proyecto NetBeans
build.xml                 → Configuración de build (Ant)
```

## ⚙️ Estructuras de datos utilizadas

- Implementación propia de listas enlazadas y colas para el manejo de pasajeros, vuelos y colas de embarque.
- Sin uso de colecciones estándar de Java (`ArrayList`, `HashMap`, etc.), conforme a lo exigido por la letra.
- Selección de estructuras orientada a cumplir las restricciones de eficiencia (O(1), O(n), O(k)) indicadas para cada operación.

## 🛠️ Tecnologías

- Java
- NetBeans (proyecto Ant provisto por la cátedra)
- JUnit para pruebas unitarias

## 🚀 Cómo ejecutar el proyecto

1. Cloná el repositorio:
   ```
   git clone https://github.com/ayelenferrer/aed-ort-2026.git
   ```
2. Abrí el proyecto en NetBeans.
3. Compilá y ejecutá el proyecto.
4. Corré las pruebas unitarias ubicadas en la carpeta `test` para validar el comportamiento del sistema.

