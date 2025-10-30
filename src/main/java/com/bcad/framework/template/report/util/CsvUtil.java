package com.bcad.framework.template.report.util;

import com.bcad.framework.template.report.model.LoggingActivity;

public class CsvUtil {
    private CsvUtil(){}

    public static String toCsvRow(LoggingActivity activity) {
        return String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s%n",
                activity.getId(),
                activity.getDateTime(),
                activity.getEndpoint(),
                activity.getErrorMessage(),
                activity.getHttpMethod(),
                activity.getRequestPayload(),
                activity.getResponsePayload(),
                activity.getStatusTransaction(),
                activity.getActor());
    }

}

