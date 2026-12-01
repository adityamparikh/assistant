package dev.jvmdocs.assistant.shell;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportRuntimeHints;

/**
 * Spring Shell 4 discovers {@code @Command} methods on Spring beans automatically under
 * Spring Boot, so {@code @CommandScan} is no longer needed.
 */
@Configuration
@ImportRuntimeHints(HintsRegistrar.class)
public class ShellConfig {
}
