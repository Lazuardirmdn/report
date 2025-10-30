package com.bcad.framework.template.report.controller;

import com.bcad.framework.template.report.dto.response.ActivityLogResponse;
import com.bcad.framework.template.report.service.LogActivityReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/report-activity")
@RequiredArgsConstructor
public class LogActivityController {

    private final LogActivityReportService logActivityReportService;

    @GetMapping("/get")
    public Mono<ActivityLogResponse> getReportActivity(
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate,
            @RequestParam(value = "offset", required = false, defaultValue = "0") Integer offset,
            @RequestParam(value = "limit", required = false, defaultValue = "10") Integer limit,
            ServerWebExchange exchange
    ) {
        return logActivityReportService.getActivityLog(startDate, endDate, offset, limit, exchange);
    }

    @GetMapping(value = "/download", produces = MediaType.TEXT_PLAIN_VALUE)
    public Mono<String> download(
            @RequestParam(value = "startDate", required = false) String startDate,
            @RequestParam(value = "endDate", required = false) String endDate,
            @RequestParam(value = "offset", required = false, defaultValue = "0") Integer offset,
            @RequestParam(value = "limit", required = false, defaultValue = "10") Integer limit,
            ServerWebExchange exchange
    ) {
        return logActivityReportService.downloadActivityLog(startDate, endDate, offset, limit, exchange);
    }
}
