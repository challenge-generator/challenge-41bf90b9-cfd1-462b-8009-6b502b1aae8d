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