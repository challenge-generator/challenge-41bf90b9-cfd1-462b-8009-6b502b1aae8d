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