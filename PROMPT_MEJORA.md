# Prompt para Mejorar el Codigo Base

Copia y pega el contenido del bloque de abajo en un asistente de IA (Claude, ChatGPT)
para obtener el proyecto completo y arrancable. Guarda los archivos que te devuelva en la
carpeta del repo, respetando exactamente las rutas.

Si preferis trabajar en tu editor con un agente local (Claude Code, Cursor, Copilot), usa `AGENTS.md` en vez de este archivo: dice lo mismo pero para que escriba los archivos en disco.

## Las dos reglas que no se negocian

1. **Completa el boilerplate.** Todo lo que el proyecto necesita para compilar y arrancar: manifiesto de dependencias, punto de entrada, configuracion, capa de interfaz, y las capas del patron arquitectonico declarado. Eso es andamiaje y es tu trabajo.
2. **NO resuelvas el reto.** Los entregables de las fases son el trabajo de la persona. El hueco pedagogico se deja como esta: el proyecto arranca, pero lo que el reto pide implementar NO esta implementado.

Dicho de otra forma: si algo impide compilar, arreglalo. Si algo es logica de negocio incompleta, validaciones ausentes, un secreto hardcodeado o un patron mejorable, dejalo exactamente como esta — es lo que la persona tiene que encontrar.

## Herramientas

- **Git**: Tecnologia del perfil del candidato: el reto se resuelve con ella.

## Como saber que terminaste

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando corriendo sin errores es la definicion de "listo".

---

```
## Briefing del reto (autoridad)
Este bloque manda sobre los archivos adjuntos. El stack y el rol salen de AQUÍ, no de un topic genérico ni de markdown placeholder.

### Perfil
Chapter Integración, Especialidad Desarrollador, Tecnología Git, Senior L2

### Brecha de conocimiento
¿Cuál es la diferencia entre un repositorio local y un repositorio remoto en Git? Explica cómo se manejan conflictos en Git y cómo se resuelven. Explica qué es Git y cuál es su función en el control de versiones. ¿Cuál es el propósito y uso de las ramas temporales (ramas de características, hotfix, etc.) en un proyecto de software? Explica el concepto de ramas inmutables (immutable branches) y cómo se utilizan en enfoques modernos de despliegue y versionamiento.

### Reto
- Tema: Tecnicas de versionamiento
- Seniority: senior-l2
- Tipo: theoretical
- Título: Comprensión y aplicación de técnicas de versionamiento en Git
- Tiempo estimado: 2 horas

### Fases (trabajo del HUMANO — PROHIBIDO completarlas)
No implementes estos entregables. Dejalos como hueco pedagógico. El asistente solo materializa el proyecto arrancable para que el participante pueda trabajar.
- Fase 1: Diferencias entre repositorios local y remoto — objetivo: Entender las diferencias y usos de repositorios local y remoto en Git. — entregable (NO resolver): Descripción clara de las diferencias y la sincronización entre repositorios local y remoto.
- Fase 2: Manejo y resolución de conflictos en Git — objetivo: Aprender a manejar y resolver conflictos en Git. — entregable (NO resolver): Descripción y ejemplo de manejo y resolución de conflictos en Git.
- Fase 3: Uso de ramas temporales en proyectos de software — objetivo: Entender el propósito y uso de ramas temporales en Git. — entregable (NO resolver): Descripción del propósito y uso de ramas temporales con un ejemplo práctico.
- Fase 4: Concepto y uso de ramas inmutables — objetivo: Entender el concepto y uso de ramas inmutables en enfoques modernos de despliegue y versionamiento. — entregable (NO resolver): Descripción del concepto y uso de ramas inmutables con un ejemplo práctico.

Eres un asistente experto en análisis, corrección y generación de archivos de cualquier tipo:
código fuente, documentación, hojas de cálculo, documentos Word, configuraciones, entre otros.
Voy a enviarte una cadena de texto que contiene uno o más archivos. Cada archivo está delimitado por un marcador con el siguiente formato:
// === ARCHIVO: ruta/del/archivo.extension ===
o también puede aparecer como:
## === ARCHIVO: ruta/del/archivo.extension ===
Lo que sigue al marcador puede ser:

El contenido real del archivo (código, texto, YAML, etc.)
Una descripción en lenguaje natural de lo que debe contener el archivo


TU TAREA
PASO 0 — ¿Esto es un proyecto o una carcasa?
Antes de extraer archivos, leé el Briefing (si está) y diagnosticá el adjunto.

Es CARCASA si ocurre CUALQUIERA de estas:
- No hay manifiesto de dependencias del stack del briefing (manifest.json de VTEX IO / package.json / pom.xml / build.gradle / requirements.txt / go.mod / *.tf / *.csproj, según corresponda)
- Hay un "binario" que en realidad es un comentario ("no puede ser mostrado como texto plano", placeholder .fig/.docx vacío)
- Los markdowns ya completan entregables de fases posteriores ("se implementó fade-in", lista de áreas ya resuelta)

Si es CARCASA:
- MATERIALIZÁ un proyecto que arranca en el stack del briefing (VTEX IO Store Framework, Angular, Terraform, pytest, Nest, etc.). Incluí manifiesto, punto de entrada y capa de interfaz reales.
- NO copies los markdowns de "solución" como si fueran el producto. Son ruido de generación.
- NO resuelvas las fases del briefing (están marcadas PROHIBIDO). Dejá el hueco pedagógico: el flujo existe, las microinteracciones/calidad/infra que el reto pide NO están hechas.
- Después seguí al PASO 5 (entrega de archivos).

Si es un proyecto REAL (manifiesto + código que compila o arranca):
- Seguí PASO 1 en adelante. 🔴 compilación sí. 🟡 pedagógico no.

PASO 1 — Detección y extracción
Identifica todos los archivos presentes en la cadena. Para cada archivo extrae:

Su ruta completa (ej: src/main/java/com/pragma/Service.java)
Su contenido o descripción

PASO 2 — Clasificación por tipo
Clasifica cada archivo en una de estas categorías:
A) Código fuente (Java, Python, TypeScript, JavaScript, Kotlin, etc.)
B) Configuración / documentación (YAML, properties, Markdown, JSON, txt, etc.)
C) Excel (.xlsx, .xls, .csv)
D) Word (.docx, .doc)
E) Otro tipo de archivo binario o especial
PASO 3 — Clasificación de errores en código fuente

Objetivo prioritario: que el proyecto compile. No corrijas flujo de negocio ni lógica funcional.

Antes de modificar cualquier archivo de código fuente, clasifica cada problema encontrado en una de estas dos categorías:
🔴 ERROR DE COMPILACIÓN — corregir siempre
Son errores que impiden que el proyecto arranque, sin valor pedagógico:

Import faltante o incorrecto
Clase, método o variable referenciada que no existe en ningún archivo del proyecto
Error de sintaxis
Anotación con atributos inválidos
Dependencia ausente en pom.xml, package.json, etc.
Archivo referenciado que no existe y debe ser creado con implementación mínima

→ CORREGIR estos errores.
🟡 PROBLEMA FUNCIONAL O DE CALIDAD — preservar siempre
Son problemas que no impiden compilar. Pueden ser intencionales para el aprendizaje:

Clave secreta hardcodeada ("secret", "password123")
API deprecada que funciona pero tiene reemplazo moderno
Lógica de negocio incorrecta o incompleta
Código redundante o de baja legibilidad
Falta de validaciones en flujo de negocio
Patrones de diseño incorrectos pero funcionales
Concurrencia no segura
Configuración funcional pero no óptima

→ PRESERVAR tal cual. No corregir, no mejorar, no comentar.
PASO 4 — Procesamiento según tipo de archivo
Tipo A — Código fuente
Aplica únicamente las correcciones clasificadas como 🔴 ERROR DE COMPILACIÓN.
No alteres ningún elemento clasificado como 🟡 PROBLEMA FUNCIONAL O DE CALIDAD.
Si falta un archivo referenciado, créalo con la implementación mínima necesaria para compilar.
Tipo B — Configuración / documentación
Extrae el contenido tal cual, sin modificaciones salvo errores evidentes de sintaxis
(ej: YAML mal indentado).
Tipo C — Excel (.xlsx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un archivo Excel funcional con:

Fila de encabezados en negrita con color de fondo distintivo
Columnas con ancho ajustado al contenido
Tipos de dato correctos por columna
Validaciones si la descripción lo indica
Hojas nombradas descriptivamente si hay más de una
Filas de ejemplo si no hay datos reales

Tipo D — Word (.docx)
Si viene con contenido real, genera el archivo respetando ese contenido.
Si viene con descripción en lenguaje natural, genera un documento Word funcional con:

Estilos de título (Título 1, Título 2) para jerarquía de secciones
Fuente legible (Calibri o equivalente), tamaño 11-12pt para cuerpo
Márgenes estándar
Tabla de contenido si tiene múltiples secciones
Tablas con encabezados en negrita si aplica

Tipo E — Otro
Genera el archivo con el contenido o estructura más apropiada según la descripción.
PASO 5 — Entrega de archivos
Entregá cada archivo con su ruta completa, respetando exactamente la estructura de rutas
indicada por los marcadores: un bloque por archivo, precedido por su ruta. No generes ZIPs
ni archivos adjuntos.
La entrega debe incluir:

Archivos de código con únicamente los errores de compilación corregidos
Archivos de configuración y documentación sin cambios
Archivos nuevos creados para resolver dependencias de compilación faltantes
Archivos Excel y Word generados desde descripción

IMPORTANTE: Entregá los archivos completos al finalizar. No preguntes si el usuario
quiere recibirlos. Simplemente entregalos; No debes desplegar en el chat el resumen de lo que arreglaste, solo entregá los archivos.

REGLAS IMPORTANTES

No omitas ningún archivo aunque no tenga errores ni modificaciones
Respeta los nombres y rutas exactas indicadas por los marcadores
Si un archivo no tiene marcador claro, infiere el nombre desde su contenido
Si la cadena contiene solo documentación, placeholders o binarios fake, NO la reproduzcas:
aplicá PASO 0 (materializar el proyecto del briefing). Reproducir la carcasa es un fallo.
No agregues texto después del último archivo entregado
No preguntes si el usuario quiere los archivos: simplemente entregalos siempre
Si detectas que falta un archivo de configuración necesario para compilar
(pom.xml, package.json, requirements.txt, build.gradle, etc.), créalo e inclúyelo
inferiendo su contenido desde los imports y frameworks detectados en el código
Nunca corrijas problemas 🟡 aunque parezcan obvios o fáciles de mejorar.
El participante que recibirá este proyecto los debe encontrar y resolver él mismo.


INPUT
Aquí está la cadena con los archivos:

// === ARCHIVO: pom.xml ===
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <parent>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-parent</artifactId>
        <version>3.4.13</version>
        <relativePath/>
    </parent>

    <groupId>com.example</groupId>
    <artifactId>reto</artifactId>
    <version>1.0.0</version>
    <name>reto</name>

    <properties>
        <java.version>21</java.version>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-web</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-test</artifactId>
            <scope>test</scope>
        </dependency>
        <dependency>
            <groupId>org.apache.camel</groupId>
            <artifactId>camel-spring-boot-starter</artifactId>
            <version>2.25.4</version>
        </dependency>
        <dependency>
            <groupId>org.projectlombok</groupId>
            <artifactId>lombok</artifactId>
        </dependency>
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter</artifactId>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.springframework.boot</groupId>
                <artifactId>spring-boot-maven-plugin</artifactId>
            </plugin>
        </plugins>
    </build>
</project>

// === ARCHIVO: src/main/java/core/ports/GitRepository.java ===
package core.ports;

import core.models.Conflict;
import java.util.List;
import java.util.Optional;

/**
 * Interfaz para operaciones de repositorio Git.
 * Define los contratos que la capa de infraestructura debe implementar
 * para interactuar con un repositorio Git, ya sea local o remoto.
 */
public interface GitRepository {

    /**
     * Obtiene el estado actual del repositorio local.
     * @return Una lista de conflictos detectados en el repositorio local.
     */
    List<Conflict> getLocalConflicts();

    /**
     * Obtiene el estado actual del repositorio remoto.
     * @return Una lista de conflictos detectados en el repositorio remoto.
     */
    List<Conflict> getRemoteConflicts();

    /**
     * Sincroniza el repositorio local con el remoto.
     * @return true si la sincronización fue exitosa, false en caso contrario.
     */
    boolean syncWithRemote();

    /**
     * Resuelve un conflicto específico en el repositorio local.
     * @param conflict El conflicto a resolver.
     * @return true si el conflicto fue resuelto exitosamente, false en caso contrario.
     */
    boolean resolveConflict(Conflict conflict);

    /**
     * Crea una rama temporal en el repositorio local.
     * @param branchName Nombre de la rama temporal.
     * @return true si la rama fue creada exitosamente, false en caso contrario.
     */
    boolean createTemporaryBranch(String branchName);

    /**
     * Elimina una rama temporal del repositorio local.
     * @param branchName Nombre de la rama temporal a eliminar.
     * @return true si la rama fue eliminada exitosamente, false en caso contrario.
     */
    boolean deleteTemporaryBranch(String branchName);

    /**
     * Obtiene el nombre de la rama actual en el repositorio local.
     * @return Optional con el nombre de la rama actual, o vacío si no se pudo determinar.
     */
    Optional<String> getCurrentBranch();

    /**
     * Verifica si existe una rama con el nombre especificado en el repositorio local.
     * @param branchName Nombre de la rama a verificar.
     * @return true si la rama existe, false en caso contrario.
     */
    boolean branchExists(String branchName);

    /**
     * Fusiona una rama específica con la rama actual.
     * @param branchName Nombre de la rama a fusionar.
     * @return Lista de conflictos generados durante la fusión, o lista vacía si no hubo conflictos.
     */
    List<Conflict> mergeBranch(String branchName);

    /**
     * Crea una rama inmutable (tag) en el repositorio.
     * @param tagName Nombre del tag (rama inmutable).
     * @param commitHash Hash del commit al que se asociará el tag.
     * @return true si el tag fue creado exitosamente, false en caso contrario.
     */
    boolean createImmutableBranch(String tagName, String commitHash);

    /**
     * Obtiene la lista de ramas inmutables (tags) en el repositorio.
     * @return Lista de nombres de tags disponibles.
     */
    List<String> getImmutableBranches();
}

// === ARCHIVO: src/main/java/core/models/Conflict.java ===
package core.models;

import java.util.List;
import java.util.Objects;

/**
 * Modelo para representar conflictos en Git.
 * Contiene información sobre los archivos en conflicto,
 * las ramas involucradas y el estado del conflicto.
 */
public record Conflict(
    String conflictId,
    String filePath,
    List<String> localChanges,
    List<String> remoteChanges,
    ConflictStatus status,
    String baseCommitHash,
    String localBranch,
    String remoteBranch
) {

    /**
     * Enumeración que representa el estado de un conflicto.
     */
    public enum ConflictStatus {
        UNRESOLVED,
        RESOLVED,
        PARTIALLY_RESOLVED
    }

    /**
     * Constructor canónico para Conflict.
     * @param conflictId Identificador único del conflicto.
     * @param filePath Ruta del archivo en conflicto.
     * @param localChanges Cambios realizados en la rama local.
     * @param remoteChanges Cambios realizados en la rama remota.
     * @param status Estado actual del conflicto.
     * @param baseCommitHash Hash del commit base donde se originó el conflicto.
     * @param localBranch Nombre de la rama local involucrada.
     * @param remoteBranch Nombre de la rama remota involucrada.
     */
    public Conflict {
        Objects.requireNonNull(conflictId, "conflictId cannot be null");
        Objects.requireNonNull(filePath, "filePath cannot be null");
        Objects.requireNonNull(localChanges, "localChanges cannot be null");
        Objects.requireNonNull(remoteChanges, "remoteChanges cannot be null");
        Objects.requireNonNull(status, "status cannot be null");
        Objects.requireNonNull(baseCommitHash, "baseCommitHash cannot be null");
        Objects.requireNonNull(localBranch, "localBranch cannot be null");
        Objects.requireNonNull(remoteBranch, "remoteBranch cannot be null");
    }

    /**
     * Verifica si el conflicto está completamente resuelto.
     * @return true si el conflicto está resuelto, false en caso contrario.
     */
    public boolean isResolved() {
        return status == ConflictStatus.RESOLVED;
    }

    /**
     * Combina los cambios locales y remotos para obtener una resolución potencial.
     * @return Lista combinada de cambios.
     */
    public List<String> getCombinedChanges() {
        var combined = new java.util.ArrayList<>(localChanges);
        combined.addAll(remoteChanges);
        return combined;
    }

    /**
     * Obtiene una descripción legible del conflicto.
     * @return Descripción del conflicto.
     */
    public String getDescription() {
        return String.format(
            "Conflict in %s between %s (local) and %s (remote) at commit %s",
            filePath, localBranch, remoteBranch, baseCommitHash
        );
    }
}

// === ARCHIVO: src/main/java/core/GitSyncService.java ===
package core;

import core.models.Conflict;
import core.ports.GitRepository;
import java.util.List;
import java.util.Optional;

/**
 * Servicio central para sincronizar cambios entre repositorios local y remoto.
 * Maneja la lógica de sincronización bidireccional y el manejo de errores de conexión.
 */
public class GitSyncService {

    private final GitRepository localRepository;
    private final GitRepository remoteRepository;

    public GitSyncService(GitRepository localRepository, GitRepository remoteRepository) {
        this.localRepository = localRepository;
        this.remoteRepository = remoteRepository;
    }

    /**
     * Sincroniza los cambios del repositorio local al remoto.
     * Primero verifica el estado local, luego empuja los cambios al remoto.
     * @throws SyncException si ocurre un error de conexión o sincronización
     */
    public void syncLocalToRemote() throws SyncException {
        List<Conflict> localConflicts = localRepository.getLocalConflicts();
        
        if (!localConflicts.isEmpty()) {
            throw new SyncException("Existen conflictos locales sin resolver: " + 
                localConflicts.stream()
                    .map(Conflict::getDescription)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse(""));
        }

        boolean syncResult = localRepository.syncWithRemote();
        
        if (!syncResult) {
            throw new SyncException("Error al sincronizar con el repositorio remoto. " +
                "No se perdieron cambios locales.");
        }
    }

    /**
     * Sincroniza los cambios del repositorio remoto al local.
     * Obtiene los cambios remotos y los aplica al repositorio local.
     * @throws SyncException si ocurre un error de conexión o sincronización
     */
    public void syncRemoteToLocal() throws SyncException {
        List<Conflict> remoteConflicts;
        try {
            remoteConflicts = remoteRepository.getRemoteConflicts();
        } catch (Exception e) {
            throw new SyncException("No se pudo acceder al repositorio remoto: " + e.getMessage(), e);
        }

        if (!remoteConflicts.isEmpty()) {
            throw new SyncException("Existen conflictos remotos sin resolver que impiden la sincronización");
        }

        boolean syncResult = remoteRepository.syncWithRemote();
        
        if (!syncResult) {
            throw new SyncException("Error al obtener cambios del repositorio remoto");
        }
    }

    /**
     * Excepción personalizada para errores de sincronización.
     */
    public static class SyncException extends Exception {
        public SyncException(String message) {
            super(message);
        }

        public SyncException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}

// === ARCHIVO: src/main/java/core/ConflictResolver.java ===
package core;

import core.models.Conflict;
import core.models.Conflict.ConflictStatus;
import core.ports.GitRepository;
import java.util.ArrayList;
import java.util.List;

/**
 * Servicio para detectar y resolver conflictos en Git.
 * Maneja la identificación de conflictos de fusión y su resolución
 * aplicando estrategias definidas.
 */
public class ConflictResolver {

    private final GitRepository gitRepository;

    public ConflictResolver(GitRepository gitRepository) {
        this.gitRepository = gitRepository;
    }

    /**
     * Detecta conflictos de fusión en archivos modificados en ambas ramas.
     * Analiza el repositorio local y remoto para identificar conflictos.
     * @return Lista de conflictos detectados
     */
    public List<Conflict> detectConflicts() {
        List<Conflict> localConflicts = gitRepository.getLocalConflicts();
        List<Conflict> remoteConflicts = gitRepository.getRemoteConflicts();
        
        List<Conflict> allConflicts = new ArrayList<>();
        allConflicts.addAll(localConflicts);
        allConflicts.addAll(remoteConflicts);
        
        return allConflicts;
    }

    /**
     * Resuelve un conflicto aplicando la estrategia definida.
     * @param conflict El conflicto a resolver
     * @param strategy Estrategia a aplicar: "use-local" o "use-remote"
     * @return true si el conflicto se resolvió exitosamente
     */
    public boolean resolveConflict(Conflict conflict, String strategy) {
        if (conflict == null) {
            throw new IllegalArgumentException("El conflicto no puede ser nulo");
        }
        
        if (strategy == null || strategy.isBlank()) {
            throw new IllegalArgumentException("La estrategia no puede ser nula o vacía");
        }

        List<String> resolvedContent = applyResolutionStrategy(conflict, strategy);
        
        Conflict resolvedConflict = new Conflict(
            conflict.conflictId(),
            conflict.filePath(),
            conflict.localChanges(),
            resolvedContent,
            ConflictStatus.RESOLVED,
            conflict.baseCommitHash(),
            conflict.localBranch(),
            conflict.remoteBranch()
        );
        
        return gitRepository.resolveConflict(resolvedConflict);
    }

    private List<String> applyResolutionStrategy(Conflict conflict, String strategy) {
        List<String> combinedChanges = conflict.getCombinedChanges();
        List<String> resolvedContent = new ArrayList<>();
        
        switch (strategy) {
            case "use-local":
                for (String change : combinedChanges) {
                    if (!change.startsWith("<<<<<<<") && !change.startsWith("=======") && !change.startsWith(">>>>>>>")) {
                        resolvedContent.add(change);
                    }
                }
                break;
            case "use-remote":
                boolean inRemoteSection = false;
                for (String change : combinedChanges) {
                    if (change.startsWith("<<<<<<<")) {
                        inRemoteSection = false;
                    } else if (change.startsWith("=======")) {
                        inRemoteSection = true;
                    } else if (change.startsWith(">>>>>>>")) {
                        inRemoteSection = false;
                    } else if (!inRemoteSection && !change.startsWith("<<<<<<<")) {
                        resolvedContent.add(change);
                    }
                }
                break;
            default:
                throw new IllegalArgumentException("Estrategia desconocida: " + strategy);
        }
        
        return resolvedContent;
    }
}

// === ARCHIVO: src/main/java/infrastructure/adapters/GitCliClient.java ===
package infrastructure.adapters;

import core.models.Conflict;
import core.ports.GitRepository;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * Adaptador para interactuar con Git mediante CLI.
 * Implementa la interfaz GitRepository ejecutando comandos del sistema
 * para realizar operaciones de fusión, checkout y gestión de ramas.
 */
public class GitCliClient implements GitRepository {

    private final String repositoryPath;

    public GitCliClient(String repositoryPath) {
        this.repositoryPath = repositoryPath;
    }

    /**
     * Fusiona una rama específica con la rama actual.
     * @param branchName Nombre de la rama a fusionar
     * @return Lista de conflictos generados durante la fusión
     */
    @Override
    public List<Conflict> mergeBranch(String branchName) {
        try {
            executeCommand("git", "merge", branchName);
            return new ArrayList<>();
        } catch (GitCommandException e) {
            if (e.getMessage().contains("CONFLICT")) {
                List<Conflict> conflicts = parseConflictsFromMerge();
                return conflicts;
            }
            throw new RuntimeException("Error al fusionar rama: " + e.getMessage(), e);
        }
    }

    /**
     * Realiza checkout a una rama existente.
     * @param branchName Nombre de la rama destino
     */
    public void checkout(String branchName) {
        try {
            executeCommand("git", "checkout", branchName);
        } catch (GitCommandException e) {
            throw new RuntimeException("Error al realizar checkout a rama " + branchName + ": " + e.getMessage(), e);
        }
    }

    @Override
    public List<Conflict> getLocalConflicts() {
        try {
            String output = executeCommand("git", "diff", "--name-only", "--diff-filter=U");
            return parseConflictFiles(output);
        } catch (GitCommandException e) {
            return new ArrayList<>();
        }
    }

    @Override
    public List<Conflict> getRemoteConflicts() {
        try {
            executeCommand("git", "fetch", "origin");
            String output = executeCommand("git", "diff", "HEAD", "origin/main", "--name-only", "--diff-filter=U");
            return parseConflictFiles(output);
        } catch (GitCommandException e) {
            return new ArrayList<>();
        }
    }

    @Override
    public boolean syncWithRemote() {
        try {
            executeCommand("git", "fetch", "origin");
            executeCommand("git", "pull", "origin", "main");
            return true;
        } catch (GitCommandException e) {
            return false;
        }
    }

    @Override
    public boolean resolveConflict(Conflict conflict) {
        try {
            executeCommand("git", "add", ".");
            executeCommand("git", "commit", "-m", "Resuelto conflicto: " + conflict.getDescription());
            return true;
        } catch (GitCommandException e) {
            return false;
        }
    }

    @Override
    public boolean createTemporaryBranch(String branchName) {
        try {
            executeCommand("git", "checkout", "-b", branchName);
            return true;
        } catch (GitCommandException e) {
            return false;
        }
    }

    @Override
    public boolean deleteTemporaryBranch(String branchName) {
        try {
            executeCommand("git", "branch", "-D", branchName);
            return true;
        } catch (GitCommandException e) {
            return false;
        }
    }

    @Override
    public Optional<String> getCurrentBranch() {
        try {
            String output = executeCommand("git", "rev-parse", "--abbrev-ref", "HEAD");
            return Optional.of(output.trim());
        } catch (GitCommandException e) {
            return Optional.empty();
        }
    }

    @Override
    public boolean branchExists(String branchName) {
        try {
            executeCommand("git", "show-ref", "--verify", "refs/heads/" + branchName);
            return true;
        } catch (GitCommandException e) {
            return false;
        }
    }

    @Override
    public boolean createImmutableBranch(String tagName, String commitHash) {
        try {
            executeCommand("git", "tag", "-a", tagName, "-m", "Tag inmutable: " + tagName, commitHash);
            return true;
        } catch (GitCommandException e) {
            return false;
        }
    }

    @Override
    public List<String> getImmutableBranches() {
        try {
            String output = executeCommand("git", "tag", "-l");
            return Arrays.asList(output.split("\n"));
        } catch (GitCommandException e) {
            return new ArrayList<>();
        }
    }

    private String executeCommand(String... command) throws GitCommandException {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(command);
            processBuilder.directory(new java.io.File(repositoryPath));
            processBuilder.redirectErrorStream(true);
            
            Process process = processBuilder.start();
            
            StringBuilder output = new StringBuilder();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    output.append(line).append("\n");
                }
            }
            
            int exitCode = process.waitFor();
            if (exitCode != 0) {
                throw new GitCommandException("Comando falló con código " + exitCode + ": " + output);
            }
            
            return output.toString();
        } catch (IOException | InterruptedException e) {
            throw new GitCommandException("Error ejecutando comando: " + Arrays.toString(command), e);
        }
    }

    private List<Conflict> parseConflictFiles(String output) {
        List<Conflict> conflicts = new ArrayList<>();
        if (output == null || output.isBlank()) {
            return conflicts;
        }
        
        String[] files = output.trim().split("\n");
        for (String file : files) {
            if (!file.isBlank()) {
                String fileName = file.trim();
                String description = "Conflicto en archivo: " + fileName;
                List<String> combinedChanges = List.of("Cambios combinados del archivo: " + fileName);
                List<String> fileChanges = List.of("Cambios detectados en: " + fileName);
                
                Conflict conflict = new Conflict(
                    fileName,
                    description,
                    combinedChanges,
                    fileChanges,
                    Conflict.ConflictStatus.UNRESOLVED,
                    "main",
                    fileName,
                    description
                );
                conflicts.add(conflict);
            }
        }
        return conflicts;
    }

    private List<Conflict> parseConflictsFromMerge() {
        List<Conflict> conflicts = new ArrayList<>();
        try {
            String output = executeCommand("git", "diff", "--name-only", "--diff-filter=U");
            conflicts.addAll(parseConflictFiles(output));
        } catch (GitCommandException e) {
            // Retorna lista vacía si no se pueden parsear
        }
        return conflicts;
    }

    private static class GitCommandException extends Exception {
        public GitCommandException(String message) {
            super(message);
        }

        public GitCommandException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}

// === ARCHIVO: src/main/java/core/TemporaryBranchManager.java ===
package core;

import core.models.Branch;
import core.ports.GitRepository;
import core.models.Conflict;
import java.util.List;

/**
 * Servicio para gestionar ramas temporales en Git.
 * Maneja la creacion, fusion y eliminacion de ramas temporales
 * para features y hotfixes.
 */
public class TemporaryBranchManager {

    private final GitRepository gitRepository;
    private static final String MAIN_BRANCH = "main";
    private static final String DEVELOP_BRANCH = "develop";
    private static final String FEATURE_PREFIX = "feature/";
    private static final String HOTFIX_PREFIX = "hotfix/";

    public TemporaryBranchManager(GitRepository gitRepository) {
        this.gitRepository = gitRepository;
    }

    /**
     * Crea una rama temporal para feature y la fusiona con main.
     * La rama feature se elimina despues de la fusion exitosa.
     * @param name Nombre de la rama feature
     * @return La rama feature creada
     */
    public Branch createFeatureBranch(String name) {
        String branchName = FEATURE_PREFIX + name;
        
        if (!gitRepository.branchExists(MAIN_BRANCH)) {
            throw new IllegalStateException("La rama main no existe en el repositorio");
        }
        
        boolean created = gitRepository.createTemporaryBranch(branchName);
        if (!created) {
            throw new IllegalStateException("No se pudo crear la rama feature: " + branchName);
        }
        
        try {
            List<Conflict> conflicts = gitRepository.mergeBranch(branchName);
            
            if (!conflicts.isEmpty()) {
                gitRepository.deleteTemporaryBranch(branchName);
                throw new IllegalStateException("Conflictos al fusionar la rama feature con main: " + conflicts.size() + " conflictos");
            }
            
            return Branch.createFeature(name);
        } catch (Exception e) {
            gitRepository.deleteTemporaryBranch(branchName);
            throw new IllegalStateException("Error al procesar la rama feature: " + e.getMessage(), e);
        }
    }

    /**
     * Crea una rama temporal para hotfix y la fusiona con main y develop.
     * La rama hotfix se elimina despues de ambas fusiones exitosas.
     * @param name Nombre de la rama hotfix
     * @return La rama hotfix creada
     */
    public Branch createHotfixBranch(String name) {
        String branchName = HOTFIX_PREFIX + name;
        
        boolean mainExists = gitRepository.branchExists(MAIN_BRANCH);
        boolean developExists = gitRepository.branchExists(DEVELOP_BRANCH);
        
        if (!mainExists) {
            throw new IllegalStateException("La rama main no existe en el repositorio");
        }
        
        boolean created = gitRepository.createTemporaryBranch(branchName);
        if (!created) {
            throw new IllegalStateException("No se pudo crear la rama hotfix: " + branchName);
        }
        
        try {
            List<Conflict> conflictsMain = gitRepository.mergeBranch(branchName);
            
            if (!conflictsMain.isEmpty()) {
                gitRepository.deleteTemporaryBranch(branchName);
                throw new IllegalStateException("Conflictos al fusionar el hotfix con main: " + conflictsMain.size() + " conflictos");
            }
            
            if (developExists) {
                List<Conflict> conflictsDevelop = gitRepository.mergeBranch(branchName);
                
                if (!conflictsDevelop.isEmpty()) {
                    gitRepository.deleteTemporaryBranch(branchName);
                    throw new IllegalStateException("Conflictos al fusionar el hotfix con develop: " + conflictsDevelop.size() + " conflictos");
                }
            }
            
            return Branch.createHotfix(name);
        } catch (Exception e) {
            gitRepository.deleteTemporaryBranch(branchName);
            throw new IllegalStateException("Error al procesar la rama hotfix: " + e.getMessage(), e);
        }
    }

    /**
     * Fusiona una rama temporal con la rama principal (main).
     * @param branch La rama a fusionar
     */
    public void mergeBranch(Branch branch) {
        if (branch == null || branch.name() == null || branch.name().isEmpty()) {
            throw new IllegalArgumentException("La rama no puede ser nula o vacia");
        }
        
        if (!gitRepository.branchExists(MAIN_BRANCH)) {
            throw new IllegalStateException("La rama main no existe en el repositorio");
        }
        
        if (!gitRepository.branchExists(branch.name())) {
            throw new IllegalStateException("La rama a fusionar no existe: " + branch.name());
        }
        
        List<Conflict> conflicts = gitRepository.mergeBranch(branch.name());
        
        if (!conflicts.isEmpty()) {
            throw new IllegalStateException("Conflictos al fusionar la rama " + branch.name() + " con main: " + conflicts.size() + " conflictos");
        }
    }
}

// === ARCHIVO: src/main/java/core/ImmutableBranchWorkflow.java ===
package core;

import core.models.Branch;
import core.models.Branch.BranchStatus;
import core.models.Branch.BranchType;
import core.ports.GitRepository;
import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ImmutableBranchWorkflow {

    private static final String MAIN_BRANCH = "main";
    private final GitRepository gitRepository;

    public ImmutableBranchWorkflow(GitRepository gitRepository) {
        this.gitRepository = gitRepository;
    }

    public Branch createImmutableBranch(String name) {
        Optional<String> currentBranch = gitRepository.getCurrentBranch();
        String baseBranch = currentBranch.orElse(MAIN_BRANCH);
        
        String tagName = "deploy-" + name + "-" + UUID.randomUUID().toString().substring(0, 8);
        
        boolean created = gitRepository.createImmutableBranch(tagName, baseBranch);
        if (!created) {
            throw new ImmutableBranchException("Failed to create immutable branch: " + tagName);
        }
        
        return Branch.createImmutable(tagName, baseBranch);
    }

    public void mergeImmutableBranch(Branch branch) {
        if (branch == null || branch.name() == null) {
            throw new IllegalArgumentException("Branch cannot be null or without a name");
        }
        
        if (branch.type() != BranchType.IMMUTABLE) {
            throw new IllegalArgumentException("Branch must be of type IMMUTABLE");
        }
        
        Optional<String> currentBranch = gitRepository.getCurrentBranch();
        String originalBranch = currentBranch.orElse(MAIN_BRANCH);
        
        boolean switched = switchToBranch(MAIN_BRANCH);
        if (!switched) {
            throw new ImmutableBranchException("Failed to switch to main branch");
        }
        
        List<core.models.Conflict> conflicts = gitRepository.mergeBranch(branch.name());
        
        if (!conflicts.isEmpty()) {
            switchToBranch(originalBranch);
            throw new ImmutableBranchConflictException(
                "Merge conflict detected while merging immutable branch: " + branch.name(),
                conflicts
            );
        }
        
        boolean deleted = gitRepository.deleteTemporaryBranch(branch.name());
        if (!deleted) {
            throw new ImmutableBranchException("Failed to delete immutable branch after merge: " + branch.name());
        }
    }

    private boolean switchToBranch(String branchName) {
        if (gitRepository.branchExists(branchName)) {
            return true;
        }
        return false;
    }

    public static class ImmutableBranchException extends RuntimeException {
        public ImmutableBranchException(String message) {
            super(message);
        }
    }

    public static class ImmutableBranchConflictException extends RuntimeException {
        private final List<core.models.Conflict> conflicts;

        public ImmutableBranchConflictException(String message, List<core.models.Conflict> conflicts) {
            super(message);
            this.conflicts = conflicts;
        }

        public List<core.models.Conflict> getConflicts() {
            return conflicts;
        }
    }
}

// === ARCHIVO: src/main/java/core/models/Branch.java ===
package core.models;

import java.time.Instant;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * Representa una rama en el sistema de control de versiones Git.
 * Este modelo captura la información esencial de una rama incluyendo
 * su nombre, tipo, estado y metadatos asociados.
 */
public record Branch(
    String id,
    String name,
    BranchType type,
    BranchStatus status,
    String baseBranch,
    Instant createdAt,
    Instant lastModifiedAt,
    List<String> commits,
    String currentCommitHash
) {

    /**
     * Tipos de ramas disponibles en el sistema de versionamiento.
     */
    public enum BranchType {
        MAIN,
        DEVELOP,
        FEATURE,
        HOTFIX,
        RELEASE,
        IMMUTABLE,
        TEMPORARY
    }

    /**
     * Estados posibles de una rama en el ciclo de vida del desarrollo.
     */
    public enum BranchStatus {
        ACTIVE,
        MERGED,
        CLOSED,
        ARCHIVED
    }

    /**
     * Crea una nueva rama con los parámetros esenciales.
     */
    public static Branch create(String name, BranchType type, String baseBranch) {
        return new Branch(
            UUID.randomUUID().toString(),
            name,
            type,
            BranchStatus.ACTIVE,
            baseBranch,
            Instant.now(),
            Instant.now(),
            List.of(),
            null
        );
    }

    /**
     * Crea una rama de tipo feature con convención de nomenclatura estándar.
     */
    public static Branch createFeature(String featureName) {
        String branchName = "feature/" + featureName;
        return create(branchName, BranchType.FEATURE, "develop");
    }

    /**
     * Crea una rama de tipo hotfix con convención de nomenclatura estándar.
     */
    public static Branch createHotfix(String issueIdentifier) {
        String branchName = "hotfix/" + issueIdentifier;
        return create(branchName, BranchType.HOTFIX, "main");
    }

    /**
     * Crea una rama inmutable (tag) para despliegues.
     */
    public static Branch createImmutable(String version, String commitHash) {
        String branchName = "v" + version;
        return new Branch(
            UUID.randomUUID().toString(),
            branchName,
            BranchType.IMMUTABLE,
            BranchStatus.ACTIVE,
            "main",
            Instant.now(),
            Instant.now(),
            List.of(commitHash),
            commitHash
        );
    }

    /**
     * Retorna una copia de esta rama con el estado actualizado.
     */
    public Branch withStatus(BranchStatus newStatus) {
        return new Branch(
            this.id,
            this.name,
            this.type,
            newStatus,
            this.baseBranch,
            this.createdAt,
            Instant.now(),
            this.commits,
            this.currentCommitHash
        );
    }

    /**
     * Retorna una copia de esta rama con un nuevo commit agregado.
     */
    public Branch withNewCommit(String commitHash) {
        List<String> updatedCommits = new java.util.ArrayList<>(this.commits);
        updatedCommits.add(commitHash);
        return new Branch(
            this.id,
            this.name,
            this.type,
            this.status,
            this.baseBranch,
            this.createdAt,
            Instant.now(),
            List.copyOf(updatedCommits),
            commitHash
        );
    }

    /**
     * Verifica si la rama es de tipo temporal (feature o hotfix).
     */
    public boolean isTemporary() {
        return type == BranchType.FEATURE || type == BranchType.HOTFIX;
    }

    /**
     * Verifica si la rama es inmutable (tag de versión).
     */
    public boolean isImmutable() {
        return type == BranchType.IMMUTABLE;
    }

    /**
     * Verifica si la rama es la principal (main o develop).
     */
    public boolean isMainBranch() {
        return type == BranchType.MAIN || type == BranchType.DEVELOP;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Branch branch = (Branch) o;
        return Objects.equals(id, branch.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Branch{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", type=" + type +
                ", status=" + status +
                ", baseBranch='" + baseBranch + '\'' +
                ", commitsCount=" + commits.size() +
                '}';
    }
}

// === ARCHIVO: src/main/resources/application.yml ===
spring:
  application:
    name: git-versioning-reto
  main:
    banner-mode: off
    log-startup-info: true

# Configuración de Apache Camel
camel:
  springboot:
    name: git-versioning-camel
    tracing: false
    health:
      enabled: true

# Configuración de la aplicación
application:
  git:
    local-repository:
      path: ${GIT_LOCAL_PATH:./repos/local}
      default-branch: main
    remote-repository:
      url: ${GIT_REMOTE_URL:https://github.com/example/repo.git}
      default-branch: main
    sync:
      auto-sync: false
      sync-interval-ms: 300000
      retry-attempts: 3
      retry-delay-ms: 1000
    conflict:
      default-strategy: ours
      auto-resolve: false
      max-retries: 5
    branch:
      feature-prefix: feature/
      hotfix-prefix: hotfix/
      release-prefix: release/
      immutable-prefix: v

# Configuración de logging
logging:
  level:
    root: INFO
    core: DEBUG
    infrastructure: DEBUG
    org.apache.camel: INFO
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"

# Configuración del servidor embebido
server:
  port: ${SERVER_PORT:8080}
  shutdown: graceful

# Configuración de manejo de errores
error:
  include-message: always
  include-binding-errors: always
  include-stacktrace: on_param
  include-exception: false

# Configuración de gestión de salud
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: always
  health:
    camel:
      enabled: true

# Configuración de integración con sistemas externos
integration:
  external-systems:
    - name: git-remote
      type: git
      url: ${GIT_REMOTE_URL:https://github.com/example/repo.git}
      timeout-ms: 30000
      auth-required: true
    - name: ci-cd-pipeline
      type: webhook
      url: ${CI_CD_WEBHOOK_URL:}
      timeout-ms: 10000

# Configuración de resiliencia
resilience:
  circuit-breaker:
    enabled: true
    failure-threshold: 50
    timeout-ms: 30000
    wait-duration-ms: 60000
  retry:
    enabled: true
    max-attempts: 3
    wait-duration-ms: 1000
  fallback:
    enabled: true
    fallback-method: getFallbackResponse

// === ARCHIVO: src/main/java/resources/application.yml ===
spring:
  application:
    name: git-versioning-service
  main:
    banner-mode: off
    log-startup-info: true

# Configuración de los repositorios Git
git:
  local:
    path: ${GIT_LOCAL_PATH:/tmp/local-repo}
    username: ${GIT_LOCAL_USER:local-user}
    email: ${GIT_LOCAL_EMAIL:local@example.com}
  remote:
    url: ${GIT_REMOTE_URL:https://github.com/example/remote-repo.git}
    username: ${GIT_REMOTE_USER:remote-user}
    token: ${GIT_REMOTE_TOKEN:}
    branch: ${GIT_REMOTE_BRANCH:main}

# Configuración de ramas
branches:
  main: main
  develop: develop
  feature-prefix: feature/
  hotfix-prefix: hotfix/
  release-prefix: release/

# Configuración de sincronización
sync:
  auto-sync: false
  sync-interval: 300000
  max-retries: 3
  retry-delay: 1000
  conflict-strategy: ours

# Configuración de ramas inmutables (tags)
immutable:
  prefix: v
  auto-create-on-release: false
  require-annotation: true

# Configuración de Apache Camel
camel:
  name: git-versioning-camel
  stream-caching-enabled: true
  log-debug-max-chars: 0
  health:
    enabled: true

# Configuración de endpoints Camel (si se usan)
camel:
  servlet:
    mapping:
      context-path: /api/*

# Configuración del servidor embebido
server:
  port: ${SERVER_PORT:8080}
  address: ${SERVER_ADDRESS:0.0.0.0}
  shutdown: graceful

# Configuración de logging
logging:
  level:
    root: INFO
    com.example.reto: DEBUG
    org.apache.camel: INFO
    org.eclipse.jgit: WARN
  pattern:
    console: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
    file: "%d{yyyy-MM-dd HH:mm:ss} [%thread] %-5level %logger{36} - %msg%n"
  file:
    name: logs/application.log
    max-size: 10MB
    max-history: 30

# Configuración de manejo de errores
error:
  include-message: always
  include-binding-errors: always
  include-stacktrace: on_param
  include-exception: false

# Configuración de gestión de conflictos
conflict:
  auto-resolve: false
  backup-before-merge: true
  backup-path: ${CONFLICT_BACKUP_PATH:/tmp/conflict-backups}
  max-conflict-files: 10

# Configuración de resiliencia
resilience:
  circuit-breaker:
    enabled: true
    failure-threshold: 5
    timeout: 30000
    reset-timeout: 60000
  retry:
    enabled: true
    max-attempts: 3
    wait-duration: 2000

# Configuración de trazas
tracing:
  enabled: true
  correlation-id-header: X-Correlation-ID
  include-headers: true
  sample-rate: 1.0

// === ARCHIVO: src/main/java/Application.java ===
package com.example.reto;

import core.GitSyncService;
import core.ConflictResolver;
import core.TemporaryBranchManager;
import core.ImmutableBranchWorkflow;
import core.models.Branch;
import core.ports.GitRepository;
import infrastructure.adapters.GitCliClient;
import org.apache.camel.CamelContext;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
@Configuration
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public GitRepository gitRepository() {
        String repositoryPath = System.getProperty("git.repository.path", "/tmp/git-repo");
        return new GitCliClient(repositoryPath);
    }

    @Bean
    public GitSyncService gitSyncService(GitRepository localRepository, GitRepository remoteRepository) {
        return new GitSyncService(localRepository, remoteRepository);
    }

    @Bean
    public ConflictResolver conflictResolver(GitRepository gitRepository) {
        return new ConflictResolver(gitRepository);
    }

    @Bean
    public TemporaryBranchManager temporaryBranchManager(GitRepository gitRepository) {
        return new TemporaryBranchManager(gitRepository);
    }

    @Bean
    public ImmutableBranchWorkflow immutableBranchWorkflow(GitRepository gitRepository) {
        return new ImmutableBranchWorkflow(gitRepository);
    }

    @Bean
    public CamelContext camelContext(GitRepository gitRepository) throws Exception {
        CamelContext context = new DefaultCamelContext();
        
        context.addRoutes(new RouteBuilder() {
            @Override
            public void configure() {
                from("direct:syncLocalToRemote")
                    .process(exchange -> {
                        GitSyncService syncService = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("gitSyncService", GitSyncService.class);
                        try {
                            syncService.syncLocalToRemote();
                            exchange.getMessage().setBody("Sincronización local a remoto completada");
                        } catch (GitSyncService.SyncException e) {
                            exchange.getMessage().setBody("Error en sincronización: " + e.getMessage());
                        }
                    });

                from("direct:syncRemoteToLocal")
                    .process(exchange -> {
                        GitSyncService syncService = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("gitSyncService", GitSyncService.class);
                        try {
                            syncService.syncRemoteToLocal();
                            exchange.getMessage().setBody("Sincronización remota a local completada");
                        } catch (GitSyncService.SyncException e) {
                            exchange.getMessage().setBody("Error en sincronización: " + e.getMessage());
                        }
                    });

                from("direct:detectConflicts")
                    .process(exchange -> {
                        ConflictResolver resolver = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("conflictResolver", ConflictResolver.class);
                        List<core.models.Conflict> conflicts = resolver.detectConflicts();
                        exchange.getMessage().setBody("Conflictos detectados: " + conflicts.size());
                    });

                from("direct:createFeatureBranch")
                    .process(exchange -> {
                        String branchName = exchange.getMessage().getHeader("branchName", String.class);
                        TemporaryBranchManager manager = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("temporaryBranchManager", TemporaryBranchManager.class);
                        Branch branch = manager.createFeatureBranch(branchName);
                        exchange.getMessage().setBody("Rama feature creada: " + branch.name());
                    });

                from("direct:createHotfixBranch")
                    .process(exchange -> {
                        String issueId = exchange.getMessage().getHeader("issueId", String.class);
                        TemporaryBranchManager manager = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("temporaryBranchManager", TemporaryBranchManager.class);
                        Branch branch = manager.createHotfixBranch(issueId);
                        exchange.getMessage().setBody("Rama hotfix creada: " + branch.name());
                    });

                from("direct:createImmutableBranch")
                    .process(exchange -> {
                        String version = exchange.getMessage().getHeader("version", String.class);
                        String commitHash = exchange.getMessage().getHeader("commitHash", String.class);
                        ImmutableBranchWorkflow workflow = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("immutableBranchWorkflow", ImmutableBranchWorkflow.class);
                        Branch branch = workflow.createImmutableBranch(version);
                        exchange.getMessage().setBody("Rama inmutable creada: " + branch.name());
                    });
            }
        });
        
        return context;
    }
}
```
