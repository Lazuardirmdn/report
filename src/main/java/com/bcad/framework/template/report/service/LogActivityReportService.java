package com.bcad.framework.template.report.service;

import com.bcad.framework.template.report.dto.response.ActivityLogResponse;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

public interface LogActivityReportService {
    Mono<ActivityLogResponse> getActivityLog(String startDate, String endDate, Integer offset, Integer limit, ServerWebExchange exchange);

    Mono<String> downloadActivityLog(String startDate, String endDate, Integer offset, Integer limit, ServerWebExchange exchange);
}
