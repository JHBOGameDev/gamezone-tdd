# GameZone TDD - Sistema de Registro de Jugadores

Proyecto de pruebas unitarias aplicando TDD para el curso
Testing y Validación de Software - Maestría en Ingeniería de Software,
Universidad de La Sabana.

## Integrantes
- Jose Haider Barreto Oliveros

## Dominio
Sistema de registro de jugadores para GameZone que valida:
estado de ban, username (4-20 chars, sin espacios),
región, tipo de cuenta y rango de edad (8-99 años).

## Tecnologías
- Java 21
- JUnit 5.10.2
- JaCoCo 0.8.12
- Maven 3.9.11

## Estructura del proyecto
```
src/
├── main/java/edu/unisabana/gamezone/
│   └── domain/
│       ├── model/    # Player, Region, TipoCuenta, RegistroResultado
│       └── service/  # GameRegistry
└── test/java/edu/unisabana/gamezone/
    └── domain/
        └── service/  # GameRegistryTest
```

## Ejecución
```bash
mvn clean test
mvn jacoco:report
```

El reporte de cobertura se genera en `target/site/jacoco/index.html`.

## Resultados
- 15 tests ejecutados, 0 fallos
- Cobertura instrucciones: 100%
- Cobertura ramas: 96%

## Documentación
Toda la documentación está en el [Wiki del repositorio](../../wiki).