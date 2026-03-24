package com.databi.BI.basemetrics.vo;

import com.fasterxml.jackson.annotation.JsonAnyGetter;

import java.util.Map;

/**
 * 基地指标汇总视图对象
 * 包含准确率(AVG_ACCURACY_RATE)、在线率、读取率(READ_RATE)，按周/月/年区分
 */
public class BaseMetricsVO {

    private final Map<String, Object> data;

    public BaseMetricsVO(Map<String, Object> data) {
        this.data = data;
    }

    @JsonAnyGetter
    public Map<String, Object> getData() {
        return data;
    }
}
