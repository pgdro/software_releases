package io.github.pgdro.software.releases.cli.commands;

import io.github.pgdro.tools.core.InteractiveInputClass;
import io.github.pgdro.tools.core.log.LogExposureClass;
import io.github.pgdro.tools.dynamic.GithubApiClass;
import io.github.pgdro.tools.dynamic.GithubApiClass.LatestVersion;
import picocli.CommandLine;

/**
 * Retrieves latest version details for Github repositories
 */
@CommandLine.Command(
        name = "GetLatestVersionForGithubRepositories",
        description = "Retrieves latest version details for Github repositories")
public class GetLatestVersionForGithubRepositories implements Runnable {
    /**
     * packageName to consider (1 or many)
     */
    @CommandLine.Option(
            names = {"-groan", "--githubRepositoryOwnerAndName"},
            description = "Github repository using format <owner>/<name>",
            arity = InteractiveInputClass.ARITY_ONE_OR_MORE,
            required = true)
    private static String[] repositories;

    /**
     * Main logic of the command
     */
    @Override
    public void run() {
        final GithubApiClass resolver = new GithubApiClass();
        for (final String repository : repositories) {
            final String[] repoPieces = repository.split("/");
            final LatestVersion crtVersion = resolver.latest(repoPieces[0], repoPieces[1]);
            final String strFeedback = String.format("For given GitHub repository %s relevant information is: {%s}",
                    repository,
                    crtVersion);
            LogExposureClass.LOGGER.info(strFeedback);
        }
    }

}
