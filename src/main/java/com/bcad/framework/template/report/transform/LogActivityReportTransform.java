package com.bcad.framework.template.report.transform;

import com.bcad.framework.template.report.constant.ErrorConstant;
import com.bcad.framework.template.report.dto.response.ActivityLogResponse;
import com.bcad.framework.template.report.dto.response.BaseResponse;
import com.bcad.framework.template.report.model.LoggingActivity;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.springframework.web.server.ServerWebExchange;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface LogActivityReportTransform {

    default ActivityLogResponse logActivityTranformSuccess(List<LoggingActivity> activityList, ServerWebExchange exchange) {
        ActivityLogResponse response = new ActivityLogResponse();
        List<ActivityLogResponse.ActivityLog> activityLogList = new ArrayList<>();
        for (LoggingActivity activity : activityList) {
            ActivityLogResponse.ActivityLog activityLog = getActivityLog(activity);
            activityLogList.add(activityLog);
        }
        response.setActivityLogs(activityLogList);
        response.setTimestamp(LocalDateTime.now());
        response.setPath(exchange.getRequest().getURI().getPath());
        response.setFailure(false);

        BaseResponse.DetailResponse detailResponse = new BaseResponse.DetailResponse();
        detailResponse.setCode(ErrorConstant.SUCCESS.getCode());
        detailResponse.setMessage(ErrorConstant.SUCCESS.getMessage());
        response.setDetailResponse(detailResponse);

        return response;
    }

    private static ActivityLogResponse.ActivityLog getActivityLog(LoggingActivity activity) {
        ActivityLogResponse.ActivityLog activityLog = new ActivityLogResponse.ActivityLog();
        activityLog.setId(activity.getId().toString());
        activityLog.setActor(activity.getActor());
        activityLog.setResponsePayload(activity.getResponsePayload());
        activityLog.setEndpoint(activity.getEndpoint());
        activityLog.setDateTime(activity.getDateTime());
        activityLog.setErrorMessage(activity.getErrorMessage());
        activityLog.setHttpMethod(activity.getHttpMethod());
        activityLog.setStatusTransaction(activity.getStatusTransaction());
        activityLog.setTraceId(activity.getTraceId());
        return activityLog;
    }
}
