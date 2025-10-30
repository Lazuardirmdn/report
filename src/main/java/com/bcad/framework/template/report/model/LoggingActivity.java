package com.bcad.framework.template.report.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Table(value = "activity_log", schema = "logging")
public class LoggingActivity {

    @Id
    private UUID id;

    @Column("trace_id")
    private String traceId;

    @Column("http_method")
    private String httpMethod;

    @Column("endpoint")
    private String endpoint;

    @Column("request_payload")
    private String requestPayload;

    @Column("response_payload")
    private String responsePayload;

    @Column("status_transaction")
    private String statusTransaction;

    @Column("error_message")
    private String errorMessage;

    @Column("actor")
    private String actor;

    @Column("date_time")
    private LocalDateTime dateTime;
}
