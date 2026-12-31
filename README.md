# Comprensión y aplicación de técnicas de versionamiento en Git

En el contexto de un proyecto de software de banca, se requiere comprender y aplicar las técnicas de versionamiento utilizando Git. El sistema de banca tiene un repositorio local y uno remoto, y se gestionan conflictos y ramas temporales para el desarrollo de nuevas características y correcciones urgentes. Las ramas inmutables se utilizan para despliegues y versionamiento modernos.

## Informacion General

| Campo | Valor |
|-------|-------|
| **Tema** | Tecnicas de versionamiento |
| **Nivel** | senior-l2 |
| **Tipo** | theoretical |
| **Tiempo estimado** | 2 horas |

## Stack

- **Lenguaje:** Java
- **Framework:** Spring Boot 3.5
- **Version:** 21

## Fases del Reto

### Fase 0: Configuración del Proyecto

**Objetivo:** Tener el proyecto base del reto funcionando en tu máquina: clonar el repositorio, instalar las herramientas y ejecutar el comando de validación del esqueleto antes de empezar a practicar.

**Tiempo estimado:** 15-30 minutos

**Instrucciones:**

- Instala las herramientas para ejecutar el proyecto: JDK 17+ y Maven 3.9+.
- Clona el repositorio del reto (el enlace viene en la entrega del reto y en la sección "Repositorio del Proyecto" del PDF) y ábrelo en tu IDE.
- Instala las dependencias y ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package` en la raíz del repositorio.
- Si el comando falla, revisa el mensaje: puede deberse a bloques de práctica (`TODO(reto)`) todavía vacíos; el resto del repositorio no debería romperlo.
- Ubica los archivos de práctica: son los que contienen `TODO(reto)` (búscalos en el repositorio). Lee el README.md y el AGENTS.md antes de empezar.

**Entregable:** Ejecuta `mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package`; esto solo valida el esqueleto del proyecto, no las fases. Si falla, revisa el mensaje antes de tocar código.

<details>
<summary>Pistas de conocimiento</summary>

- Los archivos con `TODO(reto)` son el ejercicio: el resto del repositorio ya está resuelto y no hace falta tocarlo.
- Si el comando falla, revisa la versión de las herramientas instaladas antes de modificar código.
- AGENTS.md describe el reto, el comando y las reglas del repositorio.

</details>

### Fase 1: Diferencias entre repositorios local y remoto

**Objetivo:** Entender las diferencias y usos de repositorios local y remoto en Git.

**Tiempo estimado:** 30 minutos

**Instrucciones:**

- Investiga y describe las diferencias entre un repositorio local y uno remoto en Git.
- Explica cómo se sincronizan los cambios entre ambos repositorios.

**Entregable:** Descripción clara de las diferencias y la sincronización entre repositorios local y remoto.

<details>
<summary>Pistas de conocimiento</summary>

- Conceptos básicos de Git
- Flujo de trabajo en Git

</details>

### Fase 2: Manejo y resolución de conflictos en Git

**Objetivo:** Aprender a manejar y resolver conflictos en Git.

**Tiempo estimado:** 30 minutos

**Instrucciones:**

- Describe cómo se manejan y resuelven los conflictos en Git.
- Proporciona un ejemplo de un conflicto y su resolución.

**Entregable:** Descripción y ejemplo de manejo y resolución de conflictos en Git.

<details>
<summary>Pistas de conocimiento</summary>

- Estrategias de resolución de conflictos
- Herramientas de Git para manejar conflictos

</details>

### Fase 3: Uso de ramas temporales en proyectos de software

**Objetivo:** Entender el propósito y uso de ramas temporales en Git.

**Tiempo estimado:** 30 minutos

**Instrucciones:**

- Explica el propósito y uso de ramas temporales (ramas de características, hotfix, etc.) en un proyecto de software.
- Describe un escenario en el que se utilizaría una rama temporal.

**Entregable:** Descripción del propósito y uso de ramas temporales con un ejemplo práctico.

<details>
<summary>Pistas de conocimiento</summary>

- Estrategias de ramificación en Git
- Mejores prácticas para el uso de ramas temporales

</details>

### Fase 4: Concepto y uso de ramas inmutables

**Objetivo:** Entender el concepto y uso de ramas inmutables en enfoques modernos de despliegue y versionamiento.

**Tiempo estimado:** 30 minutos

**Instrucciones:**

- Explica qué son las ramas inmutables y cómo se utilizan en enfoques modernos de despliegue y versionamiento.
- Proporciona un ejemplo de cómo se implementan ramas inmutables en un proyecto de software.

**Entregable:** Descripción del concepto y uso de ramas inmutables con un ejemplo práctico.

<details>
<summary>Pistas de conocimiento</summary>

- Enfoques modernos de despliegue y versionamiento
- Ventajas de usar ramas inmutables

</details>

## Dimensiones Evaluadas

- **queEs**: ¿Qué es Git y cuál es su función en el control de versiones?
- **paraQueSirve**: ¿Cuál es el propósito y uso de las ramas temporales en un proyecto de software?
- **comoSeUsa**: ¿Cómo se manejan y resuelven los conflictos en Git?
- **erroresComunes**: ¿Cuáles son los errores comunes al trabajar con ramas en Git?
- **queDecisionesImplica**: ¿Qué decisiones implica el uso de ramas inmutables en un proyecto de software?

## Criterios de Evaluacion

- Explicación de las diferencias entre repositorios local y remoto en Git.
- Descripción de cómo se manejan y resuelven los conflictos en Git.
- Explicación del propósito y uso de ramas temporales en un proyecto de software.
- Descripción del concepto y uso de ramas inmutables en enfoques modernos de despliegue y versionamiento.

## Mapa de fases

La **Fase 0** es clonar el repositorio, instalar dependencias y validar el esqueleto del proyecto. Las fases 1 a 4 requieren implementación manual: el comando de Maven no las verifica.

| Fase | Pieza (skill) | Archivo:simbolo | Criterios | Comando |
|------|---------------|-----------------|-----------|---------|
| f1 — Diferencias entre repositorios local y remoto | Sincronización entre repositorios local y remoto | — | El participante describe las diferencias entre repositorios local y remoto.; El participante demuestra cómo sincronizar cambios entre repositorios local y remoto. | — |
| f2 — Manejo y resolución de conflictos en Git | Detección y resolución de conflictos en Git | — | El participante describe cómo se generan conflictos en Git.; El participante resuelve conflictos de fusión en un escenario simulado. | — |
| f2 — Manejo y resolución de conflictos en Git | Interacción con Git mediante CLI para manejo de conflictos | — | El participante describe cómo se generan conflictos en Git.; El participante resuelve conflictos de fusión en un escenario simulado. | — |
| f3 — Uso de ramas temporales en proyectos de software | Gestión de ramas temporales en Git | — | El participante describe el propósito de las ramas temporales.; El participante implementa un flujo de trabajo con ramas temporales para features y hotfix. | — |
| f4 — Concepto y uso de ramas inmutables | Implementación de ramas inmutables en flujos de despliegue | — | El participante describe el concepto de ramas inmutables.; El participante implementa un flujo de trabajo con ramas inmutables para despliegue continuo. | — |

## Herramientas

- **Git**: Tecnologia del perfil del candidato: el reto se resuelve con ella.

## Verificacion

Ejecuta este comando; solo valida el esqueleto del proyecto (no verifica las fases, que requieren implementación manual). Si falla, revisa el mensaje antes de tocar codigo:

```bash
mvn -q -B -DskipTests -Dspring-boot.repackage.skip=true package
```

---

*Reto generado automaticamente por Challenge Generator - Pragma*