# AGENTS.md

Instrucciones para el agente de IA que abra este repositorio (Claude Code, Cursor, Codex, Copilot, Gemini). Se cargan solas: no hay que pegar nada en ningun chat.

## Que es este repositorio

Es el codigo base de un reto de aprendizaje de Pragma: **Comprensión y aplicación de técnicas de versionamiento en Git**.

| | |
|---|---|
| Tema | Tecnicas de versionamiento |
| Nivel | senior-l2 |
| Chapter | Integración — Desarrollo |
| Especialidad | Transaccional |
| Stack | Java / Spring Boot 3.5 |
| Patron arquitectonico | capas estándar |
| Tiempo estimado | 2 horas |

## Herramientas

- **Git**: Tecnologia del perfil del candidato: el reto se resuelve con ella.

## Receta del stack

Esqueleto obligatorio:

- `pom.xml en la raiz`
- `clase con @SpringBootApplication`
- `application.yml con las rutas y endpoints externos`
- `domain con el modelo canonico del mensaje`
- `application con el orquestador de la integracion`
- `infrastructure con productor, consumidor y cliente del sistema externo`

Trampas conocidas:

- TODA `<version>` del pom va con tres segmentos, la del parent y la de cada dependencia. Dos segmentos no resuelven.
- Apache Camel se integra con `camel-spring-boot-starter` y su BOM `camel-spring-boot-bom`. La version del BOM tiene que EXISTIR: si no podes afirmar cual es, usa solo el starter sin BOM en vez de inventar un numero (`camel-spring-boot-bom:3.20.0` no existe y mata el build).
- Spring Boot 3 usa `jakarta.*`, nunca `javax.*`.

Dependencias:

- org.springframework.boot:spring-boot-starter-web
- org.springframework.boot:spring-boot-starter-test
- org.apache.camel:camel-spring-boot-starter 2.25.4
- org.projectlombok:lombok
- org.springframework.boot:spring-boot-starter

## Tu tarea

Dejar este proyecto en estado **verificable**: que el comando de verificacion corra sin errores. Escribi los archivos en disco, en este repositorio. No generes ZIPs ni archivos adjuntos.

En orden:

1. Corre `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` y mira que falla.
2. Completa lo que falte de la lista de abajo: manifiesto de dependencias, punto de entrada, capa de interfaz y las capas del patron declarado.
3. Arregla SOLO los errores que impiden compilar o arrancar.
4. Volve a correr `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` hasta que pase.
5. Pará ahí.

## Regla dura: las fases son trabajo del humano

**PROHIBIDO implementar los entregables de las fases.** El valor del reto esta en que la persona los resuelva. Tu trabajo es que tenga un proyecto que arranca; el hueco pedagogico se queda como esta.

No resuelvas nada de esto:

- **Fase 1 — Diferencias entre repositorios local y remoto**: Descripción clara de las diferencias y la sincronización entre repositorios local y remoto.
- **Fase 2 — Manejo y resolución de conflictos en Git**: Descripción y ejemplo de manejo y resolución de conflictos en Git.
- **Fase 3 — Uso de ramas temporales en proyectos de software**: Descripción del propósito y uso de ramas temporales con un ejemplo práctico.
- **Fase 4 — Concepto y uso de ramas inmutables**: Descripción del concepto y uso de ramas inmutables con un ejemplo práctico.

Distincion operativa:

- **Arreglar** (si): import faltante, tipo que no existe, dependencia sin declarar, error de sintaxis, archivo referenciado que no existe.
- **No tocar** (no): logica de negocio incompleta, validaciones ausentes, secretos hardcodeados, APIs deprecadas que funcionan, concurrencia insegura, patrones mejorables. Eso es lo que la persona tiene que encontrar.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y correr las pruebas de aceptacion: todas fallan porque la logica de cada pieza esta pendiente.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Prueba | Comando |
|------|---------------|-----------------|-----------|--------|---------|
| f1 — Diferencias entre repositorios local y remoto | Sincronización entre repositorios local y remoto | — | El participante describe las diferencias entre repositorios local y remoto.; El participante demuestra cómo sincronizar cambios entre repositorios local y remoto. | — | — |
| f2 — Manejo y resolución de conflictos en Git | Detección y resolución de conflictos en Git | — | El participante describe cómo se generan conflictos en Git.; El participante resuelve conflictos de fusión en un escenario simulado. | — | — |
| f2 — Manejo y resolución de conflictos en Git | Interacción con Git mediante CLI para manejo de conflictos | — | El participante describe cómo se generan conflictos en Git.; El participante resuelve conflictos de fusión en un escenario simulado. | — | — |
| f3 — Uso de ramas temporales en proyectos de software | Gestión de ramas temporales en Git | — | El participante describe el propósito de las ramas temporales.; El participante implementa un flujo de trabajo con ramas temporales para features y hotfix. | — | — |
| f4 — Concepto y uso de ramas inmutables | Implementación de ramas inmutables en flujos de despliegue | — | El participante describe el concepto de ramas inmutables.; El participante implementa un flujo de trabajo con ramas inmutables para despliegue continuo. | — | — |

## Pruebas de aceptacion y ubicacion de la logica

Las pruebas de aceptacion (columna "Prueba" de la tabla) son de **solo lectura**: definen que significa "listo". No las edites, no las borres y no les agregues `skip`; lo que se resuelve es el codigo de cada pieza.

La logica de cada pieza va en su archivo; no la muevas a otro.

## Lo que falta y tenes que completar

No se detectaron huecos: estan los archivos declarados, el boilerplate del stack y ninguna referencia quedo colgando. Igual corre el comando de verificacion — que los archivos existan no garantiza que compilen.

### Presentes (12)

- `pom.xml`
- `src/main/java/core/ports/GitRepository.java`
- `src/main/java/core/models/Conflict.java`
- `src/main/java/core/GitSyncService.java`
- `src/main/java/core/ConflictResolver.java`
- `src/main/java/infrastructure/adapters/GitCliClient.java`
- `src/main/java/core/TemporaryBranchManager.java`
- `src/main/java/core/ImmutableBranchWorkflow.java`
- `src/main/java/core/models/Branch.java`
- `src/main/resources/application.yml`
- `src/main/java/resources/application.yml`
- `src/main/java/Application.java`

### Capas del patron declarado

Son las capas que la propuesta arquitectonica plantea, marcadas segun existan hoy en el repo. Orientan donde poner el codigo nuevo; no son una condicion para compilar.

- `src/main/java/com/banca/integration` (ausente)
- `src/main/java/com/banca/integration/core` (ausente)
- `src/main/java/com/banca/integration/core/ports` (ausente)
- `src/main/java/com/banca/integration/core/models` (ausente)
- `src/main/java/com/banca/integration/infrastructure/adapters` (ausente)
- `src/main/java/com/banca/integration/infrastructure/config` (ausente)
- `src/main/resources` (presente)
- `src/test/java/com/banca/integration` (ausente)

## Verificacion

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

Ese comando pasando es la definicion de "terminado" para vos.

## Convenciones que tenes que respetar

- Un solo ecosistema: no declares librerias de otro lenguaje ni mezcles gestores de paquetes.
- Toda libreria que uses tiene que estar declarada en el manifiesto de dependencias.
- Todo import declarado tiene que usarse; todo tipo usado tiene que existir o venir de una dependencia declarada.
- El patron es **capas estándar**: los contratos (interfaces, puertos) los define la capa interna y los implementa la externa, nunca al revés.
- Los archivos que crees llevan implementacion real, no stubs: sin `TODO`, sin cuerpos vacios, sin `// getters y setters`.

## Contexto del candidato

Sirve para calibrar el nivel del codigo, no para resolver las fases.

- Perfil: Chapter Integración, Especialidad Desarrollador, Tecnología Git, Senior L2
- Brecha que el reto ataca: ¿Cuál es la diferencia entre un repositorio local y un repositorio remoto en Git? Explica cómo se manejan conflictos en Git y cómo se resuelven. Explica qué es Git y cuál es su función en el control de versiones. ¿Cuál es el propósito y uso de las ramas temporales (ramas de características, hotfix, etc.) en un proyecto de software? Explica el concepto de ramas inmutables (immutable branches) y cómo se utilizan en enfoques modernos de despliegue y versionamiento.

---

*Generado por Challenge Generator — Pragma. `README.md` tiene el enunciado completo del reto para la persona. `PROMPT_MEJORA.md` es la variante para pegar en un chat, si se prefiere ese flujo.*
