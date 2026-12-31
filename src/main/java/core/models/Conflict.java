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