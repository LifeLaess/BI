package com.databi.BI.accuracy.vo;

import com.fasterxml.jackson.annotation.JsonAnyGetter;

import java.util.Map;

/**
 * 追溯准确率视图对象 - API 返回
 * 主字段：AVG_ACCURACY_RATE
 */
public class ProcessAccuracyRateVO {

    private final Map<String, Object> data;

    public ProcessAccuracyRateVO(Map<String, Object> data) {
        this.data = data;
    }

    @JsonAnyGetter
    public Map<String, Object> getData() {
        return data;
    }
}
