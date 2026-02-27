# Smart Task

Aplicación de gestión de tareas desarrollada en Java para Talento Digital.

## Requisitos

- Java 17 o superior
- Maven 3.6+

## Instalación

1. Clonar el repositorio:
```bash
git clone <url-del-repositorio>
cd smart-task
```

2. Compilar el proyecto:
```bash
mvn clean package
```

## Ejecución

### Opción 1: Ejecutar con Maven
```bash
mvn exec:java -Dexec.mainClass="sence.smarttask.Main"
```

### Opción 2: Ejecutar el JAR generado
```bash
java -jar target/smarttask-0.0.1-SNAPSHOT.jar
```

## Funcionalidades

- ✅ Agregar tareas con prioridad (Normal/Urgente)
- ✅ Ver todas las tareas
- ✅ Completar tareas
- ✅ Eliminar tareas
- ✅ Cálculo automático de duración según prioridad

## Ejecutar Tests

```bash
mvn test
```

## Estructura del Proyecto

```
src/
├── main/java/sence/smarttask/
│   ├── controllers/     # Controladores
│   ├── models/          # Modelos de dominio
│   ├── repository/      # Capa de persistencia
│   ├── services/        # Lógica de negocio
│   ├── views/           # Interfaz de usuario
│   └── utils/           # Utilidades
└── test/java/           # Tests unitarios
```

## Autor

Camilo Sanchez
