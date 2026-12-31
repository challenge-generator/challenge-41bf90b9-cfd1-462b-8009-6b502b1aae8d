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