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