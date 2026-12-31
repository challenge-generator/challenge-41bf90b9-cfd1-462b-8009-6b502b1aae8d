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