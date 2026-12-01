package dev.jvmdocs.assistant.shell;

import dev.jvmdocs.assistant.DocumentationService;
import dev.jvmdocs.assistant.api.Answer;
import dev.jvmdocs.assistant.api.Question;
import dev.jvmdocs.assistant.eol.EndOfLifeService;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.shell.core.command.annotation.Option;
import org.springframework.stereotype.Component;

import java.util.UUID;


@Component
public class SpringAssistantCommand {

    private final DocumentationService documentationService;

    public SpringAssistantCommand(DocumentationService documentationService) {
        this.documentationService = documentationService;
    }

    @Command(name = "q")
    public Answer question(@Option(longName = "question", defaultValue = "What is Spring Boot") String question) {
        return documentationService.ask(new Question(question), UUID.randomUUID().toString());

    }

    @Command(name = "eol")
    public EndOfLifeService.Response eol(@Option(longName = "question", defaultValue = "End of Life for Solr") String question) {
        return documentationService.eolResponse(new EndOfLifeService.Request(question), UUID.randomUUID().toString());

    }

}
