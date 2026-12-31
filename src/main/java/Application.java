package com.example.reto;

import core.GitSyncService;
import core.ConflictResolver;
import core.TemporaryBranchManager;
import core.ImmutableBranchWorkflow;
import core.models.Branch;
import core.ports.GitRepository;
import infrastructure.adapters.GitCliClient;
import org.apache.camel.CamelContext;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
@Configuration
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    public GitRepository gitRepository() {
        String repositoryPath = System.getProperty("git.repository.path", "/tmp/git-repo");
        return new GitCliClient(repositoryPath);
    }

    @Bean
    public GitSyncService gitSyncService(GitRepository localRepository, GitRepository remoteRepository) {
        return new GitSyncService(localRepository, remoteRepository);
    }

    @Bean
    public ConflictResolver conflictResolver(GitRepository gitRepository) {
        return new ConflictResolver(gitRepository);
    }

    @Bean
    public TemporaryBranchManager temporaryBranchManager(GitRepository gitRepository) {
        return new TemporaryBranchManager(gitRepository);
    }

    @Bean
    public ImmutableBranchWorkflow immutableBranchWorkflow(GitRepository gitRepository) {
        return new ImmutableBranchWorkflow(gitRepository);
    }

    @Bean
    public CamelContext camelContext(GitRepository gitRepository) throws Exception {
        CamelContext context = new DefaultCamelContext();
        
        context.addRoutes(new RouteBuilder() {
            @Override
            public void configure() {
                from("direct:syncLocalToRemote")
                    .process(exchange -> {
                        GitSyncService syncService = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("gitSyncService", GitSyncService.class);
                        try {
                            syncService.syncLocalToRemote();
                            exchange.getMessage().setBody("Sincronización local a remoto completada");
                        } catch (GitSyncService.SyncException e) {
                            exchange.getMessage().setBody("Error en sincronización: " + e.getMessage());
                        }
                    });

                from("direct:syncRemoteToLocal")
                    .process(exchange -> {
                        GitSyncService syncService = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("gitSyncService", GitSyncService.class);
                        try {
                            syncService.syncRemoteToLocal();
                            exchange.getMessage().setBody("Sincronización remota a local completada");
                        } catch (GitSyncService.SyncException e) {
                            exchange.getMessage().setBody("Error en sincronización: " + e.getMessage());
                        }
                    });

                from("direct:detectConflicts")
                    .process(exchange -> {
                        ConflictResolver resolver = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("conflictResolver", ConflictResolver.class);
                        List<core.models.Conflict> conflicts = resolver.detectConflicts();
                        exchange.getMessage().setBody("Conflictos detectados: " + conflicts.size());
                    });

                from("direct:createFeatureBranch")
                    .process(exchange -> {
                        String branchName = exchange.getMessage().getHeader("branchName", String.class);
                        TemporaryBranchManager manager = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("temporaryBranchManager", TemporaryBranchManager.class);
                        Branch branch = manager.createFeatureBranch(branchName);
                        exchange.getMessage().setBody("Rama feature creada: " + branch.name());
                    });

                from("direct:createHotfixBranch")
                    .process(exchange -> {
                        String issueId = exchange.getMessage().getHeader("issueId", String.class);
                        TemporaryBranchManager manager = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("temporaryBranchManager", TemporaryBranchManager.class);
                        Branch branch = manager.createHotfixBranch(issueId);
                        exchange.getMessage().setBody("Rama hotfix creada: " + branch.name());
                    });

                from("direct:createImmutableBranch")
                    .process(exchange -> {
                        String version = exchange.getMessage().getHeader("version", String.class);
                        String commitHash = exchange.getMessage().getHeader("commitHash", String.class);
                        ImmutableBranchWorkflow workflow = exchange.getContext()
                            .getRegistry()
                            .lookupByNameAndType("immutableBranchWorkflow", ImmutableBranchWorkflow.class);
                        Branch branch = workflow.createImmutableBranch(version);
                        exchange.getMessage().setBody("Rama inmutable creada: " + branch.name());
                    });
            }
        });
        
        return context;
    }
}