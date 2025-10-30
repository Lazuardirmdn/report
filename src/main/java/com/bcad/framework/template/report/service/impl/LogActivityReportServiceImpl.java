package com.bcad.framework.template.report.service.impl;

import com.bcad.framework.template.report.dto.response.ActivityLogResponse;
import com.bcad.framework.template.report.repository.LoggingRepository;
import com.bcad.framework.template.report.service.LogActivityReportService;
import com.bcad.framework.template.report.transform.LogActivityReportTransform;
import com.bcad.framework.template.report.util.CsvFileWriter;
import com.bcad.framework.template.report.util.CsvUtil;
import jakarta.ws.rs.core.HttpHeaders;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static com.bcad.framework.template.report.constant.FileConstant.OUTPUT_FILE_LOCATION;

@Service
@RequiredArgsConstructor
@Slf4j
public class LogActivityReportServiceImpl implements LogActivityReportService {

    private final LoggingRepository loggingRepository;
    private final LogActivityReportTransform logActivityReportTransform;

    @Override
    public Mono<ActivityLogResponse> getActivityLog(String startDate, String endDate, Integer offset, Integer limit, ServerWebExchange exchange) {
        log.info("[START] getActivityLog");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime start;
        try {
            start = startDate != null ? LocalDateTime.parse(startDate, formatter) : LocalDateTime.now().minusDays(10);
        } catch (Exception e) {
            log.warn("Invalid startDate format '{}', using default", startDate);
            start = LocalDateTime.now().minusDays(10);
        }

        LocalDateTime end;
        try {
            end = endDate != null ? LocalDateTime.parse(endDate, formatter) : LocalDateTime.now();
        } catch (Exception e) {
            log.warn("Invalid endDate format '{}', using default", endDate);
            end = LocalDateTime.now();
        }
        return loggingRepository.findAllByParam(start, end)
                .skip(offset != null ? offset : 0)
                .take(limit != null ? limit : 10)
                .collectList()
                .map(loggingActivities -> {
                    log.info("[END] getActivityLog, found {} records", loggingActivities.size());
                    return logActivityReportTransform.logActivityTranformSuccess(loggingActivities, exchange);
                });

    }

    @Override
    public Mono<String> downloadActivityLog(String startDate, String endDate, Integer offset, Integer limit, ServerWebExchange exchange) {
        log.info("[START] downloadActivityLog to method {} using endpoint {}", exchange.getRequest().getMethod(), exchange.getRequest().getURI().getPath());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        LocalDateTime start;
        try {
            start = startDate != null ? LocalDateTime.parse(startDate, formatter) : LocalDateTime.now().minusDays(10);
        } catch (Exception e) {
            log.warn("Invalid startDate format '{}', using default", startDate);
            start = LocalDateTime.now().minusDays(10);
        }

        LocalDateTime end;
        try {
            end = endDate != null ? LocalDateTime.parse(endDate, formatter) : LocalDateTime.now();
        } catch (Exception e) {
            log.warn("Invalid endDate format '{}', using default", endDate);
            end = LocalDateTime.now();
        }
        exchange.getResponse().getHeaders().set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=activity-log.csv");
        exchange.getResponse().getHeaders().setContentType(org.springframework.http.MediaType.TEXT_PLAIN);
        log.info("[END] downloadActivityLog");

        DateTimeFormatter safeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm");
        String startDateCsv = start.format(safeFormatter);
        String endDateCsv = end.format(safeFormatter);

        Path outputPath = Paths.get(OUTPUT_FILE_LOCATION.getValue() + "-" + startDateCsv + "-" + endDateCsv + ".csv");
        return CsvFileWriter.writeCsvToFile(loggingRepository.findAllByParam(start, end), outputPath)
                .map(path -> {
                    log.info("CSV file saved to: {}", path.toAbsolutePath());
                    return "CSV file saved";
                });
    }

}
