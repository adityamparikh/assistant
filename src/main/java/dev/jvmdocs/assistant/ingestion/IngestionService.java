package dev.jvmdocs.assistant.ingestion;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.ExtractedTextFormatter;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.resilience.annotation.Retryable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * Service for ingesting documents into a vector store for further processing or search capabilities.
 * This service is responsible for loading document resources, processing them, and storing their
 * extracted contents into a {@link VectorStore} format.
 *
 * It supports PDF document ingestion with configurable processing settings, including formatting
 * and page-specific extraction parameters.
 *
 * The service initializes by loading predefined documents during application startup
 * and provides a method for adding documents programmatically.
 */
// do this only once
@Service
public class IngestionService {

    private static final Logger log = LoggerFactory.getLogger(IngestionService.class);
    private final VectorStore vectorStore;
    @Value("classpath:/docs/spring-boot-reference.pdf")
    private Resource springBootReference;
    @Value("classpath:/docs/gradle_userguide.pdf")
    private Resource gradleUserGuide;
    @Value("classpath:/docs/apache-solr-ref-guide-8.1.pdf")
    private Resource solrReference;
    @Value("classpath:/docs/Solr_in_Action.pdf")
    private Resource solrInAction;

    public IngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void init() {

        log.info("Loading {} into Vector Store", solrInAction.getFilename());
        var config = PdfDocumentReaderConfig.builder()
                .withPageExtractedTextFormatter(new ExtractedTextFormatter.Builder()
                        .withNumberOfBottomTextLinesToDelete(0)
                        .withNumberOfTopPagesToSkipBeforeDelete(0)
                        .build())
                .withPagesPerDocument(1)
                .build();

        addToVectorStore(solrInAction, config);
        log.info("Application is ready");
    }

    // Same policy as the former Spring Retry config (maxAttempts = 10, multiplier 1.5, random backoff):
    // 1 call + 9 retries, 1s initial delay growing 1.5x, randomized up to +50%, capped at 30s.
    @Retryable(includes = Exception.class,
            maxRetries = 9,
            delay = 1000,
            multiplier = 1.5,
            jitter = 500,
            maxDelay = 30000)
    public void addToVectorStore(Resource pdfResource,
                                 PdfDocumentReaderConfig config) {
        log.info("Starting");
        var pdfReader = new PagePdfDocumentReader(pdfResource, config);
        var textSplitter = TokenTextSplitter.builder().build();
        List<Document> documents = textSplitter.apply(pdfReader.get());
        documents.stream()
                .parallel()
                .forEach(document -> vectorStore.add(Collections.singletonList(document)));
        log.info("Done");
    }
}
