package com.bcad.framework.template.report.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ActivityLogResponse extends BaseResponse{

    List<ActivityLog> activityLogs;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class ActivityLog{
        private String id;
        private String traceId;
        private String httpMethod;
        private String endpoint;
        private String requestPayload;
        private String responsePayload;
        private String statusTransaction;
        private String errorMessage;
        private String actor;
        private LocalDateTime dateTime;
    }
}
