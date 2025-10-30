package com.bcad.framework.template.report.util;
import com.bcad.framework.template.report.constant.FileConstant;
import com.bcad.framework.template.report.model.LoggingActivity;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.stream.Collectors;

public class CsvFileWriter {
    private CsvFileWriter(){}

    public static Mono<Path> writeCsvToFile(Flux<LoggingActivity> dataFlux, Path filePath) {
        return dataFlux
                .map(CsvUtil::toCsvRow)
                .startWith(FileConstant.CSV_HEADER.getValue())
                .collect(Collectors.joining())
                .flatMap(content -> {
                    try {
                        Files.writeString(filePath, content, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
                        return Mono.just(filePath);
                    } catch (IOException e) {
                        return Mono.error(e);
                    }
                });
    }
}
