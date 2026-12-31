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