# MarvelApp

Aplicación Android desarrollada en **Kotlin** para gestionar una lista de superhéroes guardada en el dispositivo.

Proyecto del módulo **Programación de Servicios y Procesos (PSP)** de 2º de DAM (IES Alonso de Madrigal, Ávila).

## Funcionalidades

- Guardar, leer, buscar por id y borrar superhéroes en local.
- Persistencia en un fichero XML mediante **SharedPreferences**.
- **Caché con caducidad (TTL)**: los datos guardados caducan a los 5 minutos.
- Serialización JSON intercambiable: **Gson** o **Kotlinx Serialization**.

## Tecnologías

| Tecnología | Uso |
|---|---|
| Kotlin | Lenguaje principal |
| Android Studio | Entorno de desarrollo |
| SharedPreferences | Persistencia local |
| Gson / Kotlinx Serialization | Conversión de objetos a JSON y de JSON a objetos |
| JUnit + MockK | Tests unitarios |
| Git + GitHub | Control de versiones, issues y pull requests |

## Arquitectura

El proyecto sigue una **arquitectura por capas** con el patrón **Repository**:

```
app/src/main/java/es/dam/psp/marvelapp/
├── core/
│   ├── cache/           AppCache, AppCacheTTL
│   ├── serialization/   JsonSerializer, GsonJsonSerializer, KotlinJsonSerializier
│   └── time/            AppTime, LocalAppTime
└── features/superheroes/
    ├── domain/          SuperHero, SuperHeroRepository, SuperHeroUseCase
    └── data/            SuperHeroDataRepository
        └── local/xml/   SuperHeroXmlLocalDataSource
```

- **domain**: modelo `SuperHero`, interfaz del repositorio y caso de uso.
- **data**: implementación del repositorio y fuente de datos local.
- **core**: componentes reutilizables (caché, serialización y tiempo), definidos con interfaces para poder cambiar la implementación.

## Tests

Tests unitarios de la caché (`AppCacheTTLTest`) con **JUnit** y **MockK**:

- Guarda la hora actual con la clave indicada.
- No caduca si no ha pasado el TTL.
- Caduca si ha pasado justo el TTL o más.
- Caduca si la clave nunca se ha guardado.

Ejecutar los tests:

```bash
./gradlew test
```

## Cómo ejecutar el proyecto

1. Clonar el repositorio:
   ```bash
   git clone https://github.com/Intissar-Agoubi/marvelapp.git
   ```
2. Abrir la carpeta en **Android Studio**.
3. Esperar a que Gradle sincronice las dependencias.
4. Ejecutar la app en un emulador o en un móvil con **Android 8.0 (API 26)** o superior.

## Estado del proyecto

En desarrollo. Próximo paso: interfaz gráfica para mostrar la lista de superhéroes.

## Autora

**Intissar Agoubi** — Desarrolladora de Aplicaciones Junior

- GitHub: [Intissar-Agoubi](https://github.com/Intissar-Agoubi)
- Portfolio: [intissar-agoubi.github.io/my-portfolio](https://intissar-agoubi.github.io/my-portfolio)
- LinkedIn: [intissar-agoubi-34b605440](https://linkedin.com/in/intissar-agoubi-34b605440)
