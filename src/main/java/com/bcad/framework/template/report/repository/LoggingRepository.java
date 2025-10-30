package com.bcad.framework.template.report.repository;

import com.bcad.framework.template.report.model.LoggingActivity;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

import java.time.LocalDateTime;
import java.util.UUID;

public interface LoggingRepository extends ReactiveCrudRepository<LoggingActivity, UUID> {

    @Query(value = "SELECT al.* FROM logging.activity_log al WHERE al.date_time > :startDate AND al.date_time <= :endDate")
    Flux<LoggingActivity> findAllByParam(LocalDateTime startDate, LocalDateTime endDate);
}
