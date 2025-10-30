package com.bcad.framework.template.report.constant;

import lombok.Getter;

@Getter
public enum FileConstant {

    OUTPUT_FILE_LOCATION("C:/temp/activity-log"),
    CSV_HEADER("id,dateTime,endpoint,errorMessage,httpMethod,requestPayload,responsePayload,statusTransaction,actor");

    private final String value;

    FileConstant(String value) {
        this.value = value;
    }
}
