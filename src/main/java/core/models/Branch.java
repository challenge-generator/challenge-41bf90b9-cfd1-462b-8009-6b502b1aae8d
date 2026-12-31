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